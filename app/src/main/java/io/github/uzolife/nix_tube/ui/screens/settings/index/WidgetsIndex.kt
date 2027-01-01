package io.github.uzolife.nix_tube.ui.screens.settings.index

import io.github.uzolife.nix_tube.R
import io.github.uzolife.nix_tube.ui.components.settings.SettingEntry
import io.github.uzolife.nix_tube.ui.components.settings.SettingsDestination
import io.github.uzolife.nix_tube.widget.core.FlowWidgetEntry
import io.github.uzolife.nix_tube.widget.core.FlowWidgets

internal object WidgetsIndex {
    fun entryFor(widget: FlowWidgetEntry) =
        SettingEntry(
            key = "widgets.${widget.id}",
            title = widget.label,
            summary = widget.description,
            section = R.string.settings_widgets_add_header,
            keywords = R.string.settings_keywords_widgets,
            destination = SettingsDestination.WIDGETS,
        )

    val all = FlowWidgets.catalog.map(::entryFor)
}
