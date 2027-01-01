package io.github.uzolife.nix_tube.innertube.models.response

import io.github.uzolife.nix_tube.innertube.models.NavigationEndpoint
import kotlinx.serialization.Serializable

@Serializable
data class ResolveUrlResponse(
    val endpoint: NavigationEndpoint? = null,
)
