import jetbrains.buildServer.configs.kotlin.*
import common.DockerBuildTemplate

version = "2024.03"

/**
 * teamcity-shared-lib
 *
 * This project exists solely to host shared Kotlin DSL code (templates,
 * step extensions, trigger helpers) that consumer projects import via
 * TeamCity's "Kotlin DSL shared settings" feature.
 *
 * How to use in a consumer project:
 *   1. In TeamCity UI: Root Project → Edit → Kotlin DSL Settings
 *      → add this repo as a "shared settings" source
 *   2. In the consumer settings.kts, add the import:
 *        import common.*
 *   3. Use the helpers directly (see tcdevopspoc for a working example)
 */
project {
    // Register the shared template so TeamCity picks it up
    template(DockerBuildTemplate)
}
