package common

import jetbrains.buildServer.configs.kotlin.BuildSteps
import jetbrains.buildServer.configs.kotlin.buildSteps.dockerCommand
import jetbrains.buildServer.configs.kotlin.buildSteps.script

/**
 * Adds a standard Docker build step.
 *
 * @param imageName      image name (without tag)
 * @param imageTag       image tag, defaults to %build.number%
 * @param dockerfilePath path to Dockerfile relative to checkout root
 * @param contextDir     Docker build context directory
 */
fun BuildSteps.dockerBuild(
    imageName: String,
    imageTag: String = "%build.number%",
    dockerfilePath: String = "Dockerfile",
    contextDir: String = "."
) {
    dockerCommand {
        name = "Build Docker Image"
        commandType = build {
            source = file {
                path = dockerfilePath
            }
            this.contextDir = contextDir
            namesAndTags = "$imageName:$imageTag"
            commandArgs = "--pull --no-cache"
        }
    }

    dockerCommand {
        name = "Tag as Latest"
        commandType = other {
            subCommand = "tag"
            commandArgs = "$imageName:$imageTag $imageName:latest"
        }
    }
}

/**
 * Adds a Docker push step.
 *
 * @param imageName      image name (without tag)
 * @param imageTag       image tag to push
 * @param registry       registry prefix (e.g. "myregistry.example.com"), empty = Docker Hub
 */
fun BuildSteps.dockerPush(
    imageName: String,
    imageTag: String = "%build.number%",
    registry: String = ""
) {
    val fullName = if (registry.isNotEmpty()) "$registry/$imageName" else imageName

    dockerCommand {
        name = "Push Image ($imageTag)"
        commandType = push {
            namesAndTags = "$fullName:$imageTag"
        }
    }

    dockerCommand {
        name = "Push Latest"
        commandType = push {
            namesAndTags = "$fullName:latest"
        }
    }
}

/**
 * Verifies expected files exist before the build.
 */
fun BuildSteps.verifyFiles(vararg paths: String) {
    script {
        name = "Verify Files"
        scriptContent = paths.joinToString("\n") { "ls -la $it" }
    }
}
