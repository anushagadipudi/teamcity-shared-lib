package common

import jetbrains.buildServer.configs.kotlin.Triggers
import jetbrains.buildServer.configs.kotlin.triggers.vcs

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
