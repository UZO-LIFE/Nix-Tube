package io.github.uzolife.nix_tube.ui.screens.settings.index

import io.github.uzolife.nix_tube.R
import io.github.uzolife.nix_tube.ui.components.settings.SettingEntry
import io.github.uzolife.nix_tube.ui.components.settings.SettingsDestination

internal object AboutIndex {
    private val page = SettingsDestination.ABOUT

    private fun entry(
        key: String,
        title: Int,
        section: Int,
        summary: Int? = null,
    ) = SettingEntry(
        key = "about.$key",
        title = title,
        summary = summary,
        section = section,
        keywords = R.string.settings_keywords_about,
        destination = page,
    )

    val changelog = entry("changelog", R.string.about_changelog, R.string.section_app, R.string.whats_new_in_flow)
    val maintainer = entry("maintainer", R.string.about_maintainer, R.string.section_contact, R.string.about_maintainer_name)
    val website = entry("website", R.string.about_website, R.string.section_contact, R.string.about_website_address)
    val github = entry("github", R.string.github_label, R.string.section_contact, R.string.github_subtitle)
    val reddit = entry("reddit", R.string.about_reddit, R.string.section_contact, R.string.about_reddit_subtitle)
    val creator = entry("creator", R.string.about_creator, R.string.section_contact, R.string.about_creator_name)
    val license = entry("license", R.string.about_license, R.string.section_legal, R.string.about_license_name)
    val newPipe = entry("newpipe", R.string.newpipe_extractor_title, R.string.section_legal, R.string.newpipe_extractor_credit)
    val notices = entry("notices", R.string.about_notices, R.string.section_legal, R.string.about_notices_summary)
    val deviceInfo = entry("device_info", R.string.about_device_info, R.string.section_device)

    // Inherited upstream website and reddit entries are hidden until Nix-Tube establishes its own destinations.
    val all = listOf(changelog, maintainer, github, creator, license, newPipe, notices, deviceInfo)
}
