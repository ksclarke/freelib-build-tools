# freelib-build-tools <br/>[![Project Status: Active – The project is being actively developed.](https://img.shields.io/badge/repo%20status-Active-brightgreen)](https://www.repostatus.org/#active) [![Build Status](https://img.shields.io/github/actions/workflow/status/ksclarke/freelib-build-tools/build.yml?branch=main&event=push&label=maven%20build)](https://github.com/ksclarke/freelib-build-tools/actions/workflows/build.yml) [![Maven](https://img.shields.io/maven-metadata/v/https/repo1.maven.org/maven2/info/freelibrary/freelib-build-tools/maven-metadata.xml.svg?colorB=brightgreen)](https://central.sonatype.com/artifact/info.freelibrary/freelib-build-tools)

### Introduction

This project is comprised of two parts. The first part, `freelib-resources`,
contains [Checkstyle](https://maven.apache.org/plugins/maven-checkstyle-plugin/) configuration
files, [PMD](https://maven.apache.org/plugins/maven-pmd-plugin/) rules, and Javadoc CSS. The second part,
`freelib-parent`, contains a set of managed dependencies, plugins, Maven profiles, and other configuration options to
simplify the creation and maintenance of Maven projects. The second part also makes using the first's resources much
easier because it pulls them in and configures them, so a child project only needs to declare the plugins it wants.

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
- `java21`–`java27` — activate automatically based on the active JDK to set `maven.compiler.release` (which PMD also
  uses as its `targetJdk`) and Javadoc JDK API links.

#### Testing

`freelib-parent` manages versions for both JUnit 4 and JUnit 5, so child projects should declare their test
dependencies without a `<version>`:

- **JUnit 5:** declare the `org.junit.jupiter` artifacts you need. Their versions come from the JUnit BOM (`junit-bom`)
  that `freelib-parent` imports. Include `junit-jupiter-engine`; without it, tests compile but never run.
- **JUnit 4:** declare `junit:junit`.

```xml
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter-api</artifactId>
    <scope>test</scope>
</dependency>
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter-engine</artifactId>
    <scope>test</scope>
</dependency>
```

Once JUnit 5 is on a project's test classpath, Surefire runs tests only through it, and any remaining JUnit 4 tests are
silently skipped. A project migrating gradually should also declare `org.junit.vintage:junit-vintage-engine` (no
version needed) until its JUnit 4 tests are converted.

Test classes are routed by name: classes ending in `IT`, `FT`, `FfOnT`, or `FfOffT` are run by Failsafe as integration
tests; every other test class (e.g., `*Test`) is run by Surefire as a unit test.

`dependency:analyze` is configured to ignore `junit-jupiter-engine`, which it would otherwise report as unused because
the engine is only loaded at runtime.

#### Code analysis

Checkstyle and PMD are opt-in: a child project runs them only if it declares `maven-checkstyle-plugin` and/or
`maven-pmd-plugin`. Their shared configuration comes from `freelib-resources` and is put in place by
`maven-dependency-plugin` and `maven-resources-plugin`, so declare those too (unless the project commits its own copies
of the files under `src/main/tools`):

```xml
<build>
    <plugins>
        <plugin>
            <artifactId>maven-dependency-plugin</artifactId>
        </plugin>
        <plugin>
            <artifactId>maven-resources-plugin</artifactId>
        </plugin>
        <plugin>
            <artifactId>maven-checkstyle-plugin</artifactId>
        </plugin>
        <plugin>
            <artifactId>maven-pmd-plugin</artifactId>
        </plugin>
    </plugins>
</build>
```

Both run during `verify` and fail the build on any violation.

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
