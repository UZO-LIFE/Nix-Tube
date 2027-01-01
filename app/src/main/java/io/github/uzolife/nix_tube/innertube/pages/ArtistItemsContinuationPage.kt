package io.github.uzolife.nix_tube.innertube.pages

import io.github.uzolife.nix_tube.innertube.models.YTItem

data class ArtistItemsContinuationPage(
    val items: List<YTItem>,
    val continuation: String?,
)
