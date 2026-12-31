package common

import jetbrains.buildServer.configs.kotlin.Template
import jetbrains.buildServer.configs.kotlin.buildFeatures.perfmon

object DockerBuildTemplate : Template({
    name = "Docker Build Template"
    description = "Shared template: build and push a Docker image"

    params {
        param("IMAGE_NAME", "")
        param("IMAGE_TAG", "%build.number%")
        param("DOCKERFILE_PATH", "Dockerfile")
        param("DOCKER_CONTEXT", ".")
        param("DOCKER_REGISTRY", "")
        param("DOCKER_USERNAME", "")
        password("DOCKER_PASSWORD", "")
    }

    steps {
        verifyFiles("%DOCKER_CONTEXT%")
        dockerLogin(
            username = "%DOCKER_USERNAME%",
            password = "%DOCKER_PASSWORD%",
            registry = "%DOCKER_REGISTRY%"
        )
        dockerBuild(
            imageName = "%IMAGE_NAME%",
            imageTag = "%IMAGE_TAG%",
            dockerfilePath = "%DOCKERFILE_PATH%",
            contextDir = "%DOCKER_CONTEXT%"
        )
        dockerPush("%IMAGE_NAME%", "%IMAGE_TAG%", "%DOCKER_REGISTRY%")
    }

    triggers {
        standardVcsTrigger()
    }

    features {
        perfmon {}
    }
})
