package io.github.uzolife.nix_tube.ui.screens.music

import io.github.uzolife.nix_tube.data.local.PlaylistRepository
import io.github.uzolife.nix_tube.data.music.model.PlaylistDetails
import io.github.uzolife.nix_tube.ui.screens.music.collection.toStoredVideo

/** Saves an album or playlist to the library with its tracks, so it plays offline from the library. */
internal suspend fun PlaylistRepository.saveMusicCollection(details: PlaylistDetails) {
    saveExternalPlaylist(
        id = details.id,
        name = details.title,
        description = details.description.orEmpty(),
        thumbnailUrl = details.thumbnailUrl,
        isMusic = true,
        videos = details.tracks.map { it.toStoredVideo() },
    )
}
