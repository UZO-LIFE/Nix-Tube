package io.github.uzolife.nix_tube.player

/** Where a video was left, as [PlaybackResumePolicy] resolves it; 0 to start over. */
fun interface ResumePositionSource {
    suspend fun resumePositionMs(videoId: String): Long
}
