package common

import jetbrains.buildServer.configs.kotlin.BuildSteps
import jetbrains.buildServer.configs.kotlin.buildSteps.script

fun BuildSteps.dockerLogin(
    username: String = "%DOCKER_USERNAME%",
    password: String = "%DOCKER_PASSWORD%",
    registry: String = ""
) {
    val registryArg = if (registry.isNotEmpty()) " $registry" else ""
    script {
        name = "Docker Login"
        scriptContent = "echo $password | docker login --username $username --password-stdin$registryArg"
    }
}

fun BuildSteps.dockerBuild(
    imageName: String,
    imageTag: String = "%build.number%",
    dockerfilePath: String = "Dockerfile",
    contextDir: String = "."
) {
    script {
        name = "Build Docker Image"
        scriptContent = "docker build --pull --no-cache -f $dockerfilePath -t $imageName:$imageTag $contextDir"
    }

    script {
        name = "Tag as Latest"
        scriptContent = "docker tag $imageName:$imageTag $imageName:latest"
    }
}

fun BuildSteps.dockerPush(
    imageName: String,
    imageTag: String = "%build.number%",
    registry: String = ""
) {
    val fullName = if (registry.isNotEmpty()) "$registry/$imageName" else imageName

    script {
        name = "Push Image ($imageTag)"
        scriptContent = "docker push $fullName:$imageTag"
    }

    script {
        name = "Push Latest"
        scriptContent = "docker push $fullName:latest"
    }
}

fun BuildSteps.verifyFiles(vararg paths: String) {
    script {
        name = "Verify Files"
        scriptContent = paths.joinToString("\n") { "ls -la $it" }
    }
}
