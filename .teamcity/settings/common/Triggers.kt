package common

import jetbrains.buildServer.configs.kotlin.Triggers
import jetbrains.buildServer.configs.kotlin.triggers.vcs

/**
 * Standard VCS trigger that fires on changes to specified paths.
 *
 * @param paths       list of path patterns to watch (e.g. "+:src/**")
 * @param branchFilter branch filter (default: all branches)
 */
fun Triggers.standardVcsTrigger(
    paths: List<String> = emptyList(),
    branchFilter: String = "+:*"
) {
    vcs {
        if (paths.isNotEmpty()) {
            triggerRules = paths.joinToString("\n") { "+:$it" }
        }
        this.branchFilter = branchFilter
    }
}
