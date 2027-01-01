package io.github.uzolife.nix_tube.di

import dagger.Lazy
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.github.uzolife.nix_tube.data.local.ViewHistory
import io.github.uzolife.nix_tube.data.localmedia.LocalMediaIds
import io.github.uzolife.nix_tube.data.localmedia.LocalSubtitles
import io.github.uzolife.nix_tube.data.recommendation.FlowNeuroEngine
import io.github.uzolife.nix_tube.data.video.OfflineSubtitleStore
import io.github.uzolife.nix_tube.data.video.VideoDownloadManager
import io.github.uzolife.nix_tube.player.EnhancedPlayerManager
import io.github.uzolife.nix_tube.player.FeedExclusionsSource
import io.github.uzolife.nix_tube.player.LocalCaptionSource
import io.github.uzolife.nix_tube.player.LocalCaptions
import io.github.uzolife.nix_tube.player.LocalCopySource
import io.github.uzolife.nix_tube.player.PlaybackResumePolicy
import io.github.uzolife.nix_tube.player.ResumePositionSource
import io.github.uzolife.nix_tube.player.WatchedSuggestions
import io.github.uzolife.nix_tube.player.WatchedSuggestionsSource
import io.github.uzolife.nix_tube.player.dlna.StreamProxyServer
import io.github.uzolife.nix_tube.player.shorts.ShortsPlayerPool
import io.github.uzolife.nix_tube.utils.PerformanceDispatcher
import kotlinx.coroutines.CoroutineDispatcher
import javax.inject.Qualifier

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class NetworkIoDispatcher

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class IoDispatcher

/**
 * Transitional providers around the player-path singletons so consumers can inject them instead of
 * reaching for the static accessors. Every provider delegates to the existing singleton, so object
 * identity and first-creation timing are unchanged (see CLAUDE.md, DI rule 10).
 */
@Module
@InstallIn(SingletonComponent::class)
object PlayerManagerModule {
    @Provides
    fun provideEnhancedPlayerManager(
        videoDownloadManager: VideoDownloadManager,
        neuroEngine: Lazy<FlowNeuroEngine>,
        localSubtitles: Lazy<LocalSubtitles>,
        offlineSubtitleStore: Lazy<OfflineSubtitleStore>,
        watchedSuggestions: Lazy<WatchedSuggestions>,
        viewHistory: Lazy<ViewHistory>,
    ): EnhancedPlayerManager =
        EnhancedPlayerManager.getInstance().also {
            it.localCopySource =
                LocalCopySource { videoId ->
                    LocalMediaIds.videoUri(videoId)?.toString() ?: videoDownloadManager.localCopyPath(videoId)
                }
            it.localCaptionSource =
                LocalCaptionSource { videoId, path ->
                    val subtitles = localSubtitles.get()
                    val own =
                        if (LocalMediaIds.isLocal(videoId)) subtitles.beside(path) else offlineSubtitleStore.get().load(videoId)
                    LocalCaptions(own + subtitles.picked(videoId), subtitles.offsetMs(videoId))
                }
            it.feedExclusionsSource = FeedExclusionsSource { neuroEngine.get().feedExclusions() }
            it.watchedSuggestionsSource = WatchedSuggestionsSource { videos -> watchedSuggestions.get().watchedAmong(videos) }
            it.resumePositionSource =
                ResumePositionSource { videoId ->
                    val history = viewHistory.get()
                    PlaybackResumePolicy.resolveStartPosition(
                        savedPosition = history.getSavedPosition(videoId),
                        durationMs = history.getSavedDuration(videoId),
                        resumeAllowed = true,
                    )
                }
        }

    @Provides
    fun provideShortsPlayerPool(): ShortsPlayerPool = ShortsPlayerPool.getInstance()

    /** Transitional: the cast proxy is still a legacy singleton, shared with DLNA casting. */
    @Provides
    fun provideStreamProxyServer(): StreamProxyServer = StreamProxyServer.getInstance()

    @Provides
    @NetworkIoDispatcher
    fun provideNetworkIoDispatcher(): CoroutineDispatcher = PerformanceDispatcher.networkIO

    @Provides
    @IoDispatcher
    fun provideIoDispatcher(): CoroutineDispatcher = PerformanceDispatcher.diskIO
}
