# freelib-build-tools <br/>[![Project Status: Active – The project is being actively developed.](https://www.repostatus.org/badges/latest/active.svg)](https://www.repostatus.org/#active) ![Maven Build](https://github.com/ksclarke/freelib-build-tools/workflows/Maven%20PR%20Build/badge.svg) [![Maven](https://img.shields.io/maven-metadata/v/https/repo1.maven.org/maven2/info/freelibrary/freelib-build-tools/maven-metadata.xml.svg?colorB=brightgreen)](https://search.maven.org/artifact/info.freelibrary/freelib-build-tools)

### Introduction

This project is comprised of two parts. The first part, `freelib-resources`,
contains [Checkstyle](https://maven.apache.org/plugins/maven-checkstyle-plugin/) configuration
files, [PMD](https://maven.apache.org/plugins/maven-pmd-plugin/) rules, and Javadoc CSS. The second part,
`freelib-parent`, contains a set of managed dependencies, plugins, Maven profiles, and other configuration options to
simplify the creation and maintenance of Maven projects. The second part also makes using the first's resources much
easier because it pulls them in and configures them for use by default.

### Using this project

This project requires **JDK 21 or higher** and **Maven 3.9.0 or higher**.

Projects wanting to take advantage of `freelib-build-tools`' simplified configuration options can configure
`freelib-parent` as their project's parent. To do this, add the following to the project's `pom.xml`:

```xml
<parent>
    <groupId>info.freelibrary</groupId>
    <artifactId>freelib-parent</artifactId>
    <version>${freelib.parent.version}</version>
</parent>
```

Once this is done, all the configuration options in `freelib-parent`, including the resources from `freelib-resources`
(unpacked into `src/main/tools` during the build), will be available to the project. One can add them to the child
project by referencing the plugins, dependencies, etc., defined in the parent project.

Several Maven profiles are also inherited from `freelib-parent`:

- `release` — attaches source and Javadoc JARs, signs artifacts with GPG, and publishes to Maven Central via
  `central-publishing-maven-plugin`.
- `sonar` — configures JaCoCo and `sonar-maven-plugin` for SonarCloud analysis.
- `versions`, `dependencies`, and `plugins` — check for stable property, dependency, and plugin updates during
  `validate` via `versions-maven-plugin`.
- `java21`–`java27` — activate automatically based on the active JDK to set `maven.compiler.release`, PMD `targetJdk`,
  and Javadoc JDK API links.

Note that `freelib-build-tools` is primarily intended for FreeLibrary projects, so some things may not be generally
useful to other projects (e.g., Javadoc CSS files). Even if one does not use the `freelib-build-tools` project directly,
there may be some tricks, tools, and conventions here that will prove useful in the creation of one's own "build tools"
project.

### Deploying with freelib-build-tools

Artifacts are published to Maven Central using Sonatype's `central-publishing-maven-plugin` and signed with
`maven-gpg-plugin` (using the Bouncy Castle `bc` signer) via the `release` profile. Releases use `flatten-maven-plugin`
with the `revision` property so that the version can be supplied dynamically at release time:

```bash
mvn -B clean deploy -Prelease -Drevision=1.0.0
```

In this repository, `.github/workflows/release.yml` runs this automatically when a new GitHub Release is published,
using `actions/setup-java` configured with `server-id: central`.

There are several secrets used by this project's GitHub Actions workflows:

 Secret and value               | Optional?                              
--------------------------------|----------------------------------------
 `SONATYPE_USERNAME`            | required for Maven Central publishing  
 `SONATYPE_PASSWORD`            | required for Maven Central publishing  
 `BUILD_KEY`                    | required for signing release artifacts 
 `BUILD_PASSPHRASE`             | required for signing release artifacts 
 `AUTO_PR_APPROVAL="[boolean]"` | yes (enables automatic PR approval)    

### Testing Project's GitHub Actions

This project uses Nektos' [Act](https://github.com/nektos/act) to test GitHub Actions locally. Act spins up a local
container with the GitHub Actions environment and runs the GitHub Action in that container. For instance, to run the
`freelib-build-tools` release workflow, one would type:

```bash
act "release" -e freelib-resources/src/test/resources/event.json
```

When Act is run, it uses the `.actrc` file in this project's directory. That file references a
`/etc/github/actions/secrets` file, in which environment variables should be defined. The variables to include in this
file are the same ones you'd configure as secrets when deploying on GitHub Actions.

*Note:* Since updating to using commit hashes in this project's GitHub Actions, running `act` no longer works. I've
submitted a ticket to request that hashes be supported.

### Contact Information

If you notice something that is broken or that needs fixing, please submit a ticket to the
project's [issues queue](https://github.com/ksclarke/freelib-build-tools/issues). If you have a question or a general
comment about the project, please use the
project's [discussion board](https://github.com/ksclarke/freelib-build-tools/discussions).

Thanks for your interest in this project!
