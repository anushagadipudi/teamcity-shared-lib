package common

import jetbrains.buildServer.configs.kotlin.vcs.GitVcsRoot

/**
 * Creates a standard Git VCS root for a GitHub repo.
 *
 * @param id      unique TeamCity ID for this root (e.g. "MyAppVcs")
 * @param name    human-readable name
 * @param repoUrl full HTTPS clone URL
 * @param branch  default branch (default: master)
 */
fun standardGitVcsRoot(
    id: String,
    name: String,
    repoUrl: String,
    branch: String = "master"
) = GitVcsRoot {
    id(id)
    this.name = name
    url = repoUrl
    this.branch = "refs/heads/$branch"
    branchSpec = "+:refs/heads/*"
}
