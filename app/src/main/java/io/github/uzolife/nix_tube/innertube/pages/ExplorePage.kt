package io.github.uzolife.nix_tube.innertube.pages

import io.github.uzolife.nix_tube.innertube.models.AlbumItem

data class ExplorePage(
    val newReleaseAlbums: List<AlbumItem>,
    val moodAndGenres: List<MoodAndGenres.Item>,
)
