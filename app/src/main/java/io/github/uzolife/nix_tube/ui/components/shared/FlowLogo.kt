package io.github.uzolife.nix_tube.ui.components.shared

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import io.github.uzolife.nix_tube.R

private const val LOGO_ASPECT = 600f / 554f

/** The Nix-Tube mark. Renders the supplied full-color artwork by default, or the monochrome mark tinted in [shapeColor]. */
@Composable
fun FlowLogo(
    modifier: Modifier = Modifier,
    shapeColor: Color = MaterialTheme.colorScheme.primary,
    @Suppress("UNUSED_PARAMETER") glyphColor: Color = MaterialTheme.colorScheme.onPrimary,
    useFullColor: Boolean = true,
) {
    Box(modifier.aspectRatio(LOGO_ASPECT)) {
        if (useFullColor) {
            Image(
                painter = painterResource(R.drawable.nix_brand_mark),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize(),
            )
        } else {
            Icon(
                painter = painterResource(R.drawable.nix_mark_mono),
                contentDescription = null,
                tint = shapeColor,
                modifier = Modifier.fillMaxSize(),
            )
        }
    }
}
