package io.github.uzolife.nix_tube.innertube.pages

import io.github.uzolife.nix_tube.innertube.models.SongItem

data class PlaylistContinuationPage(
    val songs: List<SongItem>,
    val continuation: String?,
)
