package common

import jetbrains.buildServer.configs.kotlin.Template
import jetbrains.buildServer.configs.kotlin.buildFeatures.perfmon

/**
 * Reusable build template for Docker-based projects.
 *
 * Consumer projects inherit this template and override params:
 *   - IMAGE_NAME        (required) Docker image name
 *   - DOCKERFILE_PATH   (optional) path to Dockerfile, default "Dockerfile"
 *   - DOCKER_CONTEXT    (optional) build context dir, default "."
 *   - DOCKER_REGISTRY   (optional) registry prefix for push, default ""
 *   - VCS_TRIGGER_PATHS (optional) comma-separated paths to watch
 */
object DockerBuildTemplate : Template({
    name = "Docker Build Template"
    description = "Shared template: build and optionally push a Docker image"

    params {
        param("IMAGE_NAME", "")
        param("IMAGE_TAG", "%build.number%")
        param("DOCKERFILE_PATH", "Dockerfile")
        param("DOCKER_CONTEXT", ".")
        param("DOCKER_REGISTRY", "")
        param("VCS_TRIGGER_PATHS", "")
    }

    steps {
        verifyFiles("%DOCKER_CONTEXT%")
        dockerBuild(
            imageName = "%IMAGE_NAME%",
            imageTag = "%IMAGE_TAG%",
            dockerfilePath = "%DOCKERFILE_PATH%",
            contextDir = "%DOCKER_CONTEXT%"
        )
        // Push is disabled by default — override in consumer build config if needed
        // dockerPush("%IMAGE_NAME%", "%IMAGE_TAG%", "%DOCKER_REGISTRY%")
    }

    triggers {
        standardVcsTrigger()
    }

    features {
        perfmon {}
    }
})
