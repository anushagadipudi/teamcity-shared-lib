import jetbrains.buildServer.configs.kotlin.*
import jetbrains.buildServer.configs.kotlin.buildSteps.maven
import jetbrains.buildServer.configs.kotlin.projectFeatures.buildReportTab
import jetbrains.buildServer.configs.kotlin.vcs.GitVcsRoot

/*
The settings script is an entry point for defining a TeamCity
project hierarchy. The script should contain a single call to the
project() function with a Project instance or an init function as
an argument.

VcsRoots, BuildTypes, Templates, and subprojects can be
registered inside the project using the vcsRoot(), buildType(),
template(), and subProject() methods respectively.

To debug settings scripts in command-line, run the

    mvnDebug org.jetbrains.teamcity:teamcity-configs-maven-plugin:generate

command and attach your debugger to the port 8000.

To debug in IntelliJ Idea, open the 'Maven Projects' tool window (View
-> Tool Windows -> Maven Projects), find the generate task node
(Plugins -> teamcity-configs -> teamcity-configs:generate), the
'Debug' option is available in the context menu for the task.
*/

version = "2026.3"

project {
    description = "Contains all other projects"

    features {
        buildReportTab {
            id = "PROJECT_EXT_1"
            title = "Code Coverage"
            startPage = "coverage.zip!index.html"
        }
    }

    cleanup {
        baseRule {
            preventDependencyCleanup = false
        }
    }

    subProject(TeamcitySharedLib)
}


object TeamcitySharedLib : Project({
    name = "teamcity-shared-lib"

    vcsRoot(TeamcitySharedLib_GitGithubComAnushagadipudiTeamcitySharedLibGitRefsHeadsMain)

    buildType(TeamcitySharedLib_Build)
})

object TeamcitySharedLib_Build : BuildType({
    name = "Build"

    artifactRules = ".teamcity/target/*.jar"

    vcs {
        root(TeamcitySharedLib_GitGithubComAnushagadipudiTeamcitySharedLibGitRefsHeadsMain)
    }

    steps {
        maven {
            id = "Maven2"
            goals = "package"
            pomLocation = ".teamcity/pom.xml"
            runnerArgs = "-Dmaven.test.failure.ignore=true"
        }
    }
})

object TeamcitySharedLib_GitGithubComAnushagadipudiTeamcitySharedLibGitRefsHeadsMain : GitVcsRoot({
    name = "git@github.com:anushagadipudi/teamcity-shared-lib.git#refs/heads/main"
    url = "git@github.com:anushagadipudi/teamcity-shared-lib.git"
    branch = "refs/heads/main"
    branchSpec = "refs/heads/*"
    authMethod = uploadedKey {
        uploadedKey = "id_ed25519"
    }
})
