# Simple Libraries

[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)
[![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)](https://adoptium.net/)
[![Gradle](https://img.shields.io/badge/Gradle-8.11.1-02303A?logo=gradle&logoColor=white)](https://gradle.org/)
[![Build](https://github.com/sinhsac/simple-libraries/actions/workflows/build.yml/badge.svg)](https://github.com/sinhsac/simple-libraries/actions/workflows/build.yml)

A Gradle-based Java library template configured to package a standalone fat JAR (`simple-libraries-1.0.jar`) bundling commonly used Java utilities—including Apache Commons, Jackson, Jsoup, Apache PDFBox, Apache HttpClient 5, and Selenium WebDriver—with automated GitHub Actions builds.

> **Legacy Archive**: The original Java 11 / Gradle 7.4 version is archived under release [`v0.1.0-legacy`](https://github.com/sinhsac/simple-libraries/releases/tag/v0.1.0-legacy).

## Key Features

- **Standalone Fat JAR Packaging**: Bundles all runtime classpath dependencies directly into a single executable JAR via Gradle's `jar` task (`DuplicatesStrategy.EXCLUDE`, `Main-Class: com.timsdt.helper.Application`).
- **Curated Dependency Bundle**: Pre-configured with modern, security-updated Java libraries for general utilities, JSON processing, HTTP requests, HTML parsing, PDF handling, and Selenium browser automation.
- **Zero-Install Gradle Wrapper**: Includes Gradle Wrapper `8.11.1` (`gradlew` / `gradlew.bat`) for reproducible builds across Linux, macOS, and Windows.
- **Automated CI/CD**: GitHub Actions workflow (`.github/workflows/build.yml`) runs tests and builds the JAR on JDK 17 (Temurin) on pushes and pull requests to `main`, and publishes `build/libs/` to GitHub Pages.

## Bundled Libraries & Tech Stack

- **Language & Build**: Java 17, Gradle 8.11.1 (`java-library` and `maven-publish` plugins)
- **Apache Commons & Utilities**: `commons-lang3` (3.22.0), `commons-collections4` (4.6.0), `commons-compress` (1.28.0), `commons-text` (1.15.0), `commons-math3` (3.6.1), `commons-pool2` (2.13.1), `commons-csv` (1.14.1), `commons-configuration2` (2.15.1), `commons-io` (2.22.0)
- **HTTP, HTML & PDF**: Apache `httpclient5` (5.6.5), `jsoup` (1.24.1), Apache `pdfbox` (3.0.8)
- **JSON Serialization**: Jackson `jackson-core` (2.23.0), `jackson-databind` (2.23.0), `jackson-annotations` (2.23)
- **Browser Automation**: Selenium `selenium-java` (4.54.0, including Chrome, Firefox, Edge, Safari, Remote, and DevTools drivers) and `htmlunit3-driver` (4.54.0)
- **Testing**: JUnit Jupiter (`5.14.4`)

## Project Structure

```text
simple-libraries/
├── .github/workflows/
│   └── build.yml                               # GitHub Actions CI build & gh-pages publish
├── gradle/wrapper/                             # Gradle 8.11.1 wrapper files
├── src/main/java/com/timsdt/helper/
│   └── Application.java                        # Entry-point class (Main-Class)
├── src/test/java/com/timsdt/helper/
│   └── ApplicationTest.java                    # JUnit 5 smoke tests
├── build.gradle                                # Dependencies and standalone fat JAR config
├── settings.gradle                             # Gradle project name ('simple-libraries')
├── gradlew / gradlew.bat                       # Gradle wrapper scripts
└── LICENSE
```

## Prerequisites

- **JDK 17** or higher (CI runs on Eclipse Temurin JDK 17)
- Internet access on first build to download Gradle and Maven Central dependencies

## Getting Started

### Build the Standalone JAR

```bash
git clone https://github.com/sinhsac/simple-libraries.git
cd simple-libraries

# Linux / macOS
./gradlew jar

# Windows
gradlew.bat jar
```

The standalone JAR is generated at:

```text
build/libs/simple-libraries-1.0.jar
```

### Run the JAR

```bash
java -jar build/libs/simple-libraries-1.0.jar
```

Expected output:

```text
Simple application
```

### Use as a Standalone Dependency Bundle

You can add `build/libs/simple-libraries-1.0.jar` to the classpath of another Java project or customize the `dependencies` block in `build.gradle` before running `./gradlew jar` to bundle your preferred library set.

### Run Tests

```bash
./gradlew test
```

## License

This project is licensed under the MIT License — see the [LICENSE](LICENSE) file for details.

---

[Like me](https://www.facebook.com/v2.5/plugins/like.php?layout=button_count&href=https%3A%2F%2Fgithub.com%2Fsinhsac%2Fsimple-libraries)
