<div align="center">
  <img src="https://capsule-render.vercel.app/api?type=soft&color=0:090a0f,55:111827,100:1e293b&height=175&section=header&text=UdaciSearch&fontSize=38&fontColor=f8fafc&fontAlignY=42&desc=High-Throughput%20Parallel%20Java%20Web%20Crawler%20and%20Dynamic%20Profiler&descColor=94a3b8&descAlignY=66&descSize=15&animation=fadeIn" width="100%" alt="UdaciSearch Banner" />

  <br/>

  <!-- Tech Stack Badges -->
  <a href="https://openjdk.org/"><img src="https://img.shields.io/badge/Java-17_ForkJoinPool-1E293B?logo=openjdk&style=flat-square&labelColor=090A0F&logoColor=E2E8F0" alt="Java 17" /></a>
  <a href="https://github.com/google/guice"><img src="https://img.shields.io/badge/Google_Guice-5.1.0_DI-1E293B?logo=google&style=flat-square&labelColor=090A0F&logoColor=E2E8F0" alt="Google Guice" /></a>
  <a href="https://github.com/FasterXML/jackson"><img src="https://img.shields.io/badge/Jackson-2.13.3_JSON-1E293B?logo=json&style=flat-square&labelColor=090A0F&logoColor=E2E8F0" alt="Jackson JSON" /></a>
  <a href="https://jsoup.org/"><img src="https://img.shields.io/badge/Jsoup-1.14.3_HTML-1E293B?logo=html5&style=flat-square&labelColor=090A0F&logoColor=E2E8F0" alt="Jsoup" /></a>
  <a href="https://junit.org/junit5/"><img src="https://img.shields.io/badge/JUnit_5_%26_Truth-29_Tests-1E293B?logo=junit5&style=flat-square&labelColor=090A0F&logoColor=E2E8F0" alt="JUnit 5" /></a>
  <a href="https://maven.apache.org/"><img src="https://img.shields.io/badge/Maven-Fat_JAR-1E293B?logo=apachemaven&style=flat-square&labelColor=090A0F&logoColor=E2E8F0" alt="Maven" /></a>

  <br/>

  <!-- GitHub Dynamic Badges -->
  <a href="https://github.com/j-pushkaraj/UdaciSearch/stargazers"><img src="https://img.shields.io/github/stars/j-pushkaraj/UdaciSearch?logo=github&style=flat-square&labelColor=090A0F&logoColor=E2E8F0&color=1E293B" alt="GitHub Stars" /></a>
  <a href="https://github.com/j-pushkaraj/UdaciSearch/network/members"><img src="https://img.shields.io/github/forks/j-pushkaraj/UdaciSearch?logo=github&style=flat-square&labelColor=090A0F&logoColor=E2E8F0&color=1E293B" alt="GitHub Forks" /></a>
  <img src="https://img.shields.io/github/repo-size/j-pushkaraj/UdaciSearch?logo=files&style=flat-square&labelColor=090A0F&logoColor=E2E8F0&color=1E293B" alt="Repo Size" />
  <img src="https://img.shields.io/github/last-commit/j-pushkaraj/UdaciSearch?logo=git&style=flat-square&labelColor=090A0F&logoColor=E2E8F0&color=1E293B" alt="Last Commit" />

  <br/><br/>

  <p>
    <a href="#overview"><b>Overview</b></a> •
    <a href="#features"><b>Features</b></a> •
    <a href="#architecture"><b>Architecture</b></a> •
    <a href="#configuration"><b>Configuration & Outputs</b></a> •
    <a href="#modules-tests"><b>Modules & Tests</b></a> •
    <a href="#tech-stack"><b>Tech Stack</b></a> •
    <a href="#getting-started"><b>Getting Started</b></a> •
    <a href="#structure"><b>Structure</b></a>
  </p>
</div>

<div align="center">
  <img src="https://raw.githubusercontent.com/j-pushkaraj/j-pushkaraj/main/assets/divider.svg" width="100%" alt="" />
</div>

<a id="overview"></a>
## Executive Overview

**UdaciSearch** is a high-throughput, multi-threaded **Java 17** web crawler and word-frequency analytics engine engineered to replace a legacy single-threaded crawler with a scalable **`ForkJoinPool`** work-stealing architecture.

Built around **Google Guice 5.1** dependency injection, **Java Dynamic Proxies** for non-invasive `@Profiled` method timing, **Jackson** builder-based JSON configuration/serialization, and **Jsoup** HTML parsing, UdaciSearch concurrently traverses link graphs under strict depth and deadline budgets while atomically aggregating top-N word counts with deterministic tie-breaking.

<div align="center">
  <img src="https://raw.githubusercontent.com/j-pushkaraj/j-pushkaraj/main/assets/divider.svg" width="100%" alt="" />
</div>

<a id="features"></a>
## Key Features Matrix

| Capability | Architectural Highlight | Engineering Benefit |
| :--- | :--- | :--- |
| ⚡ **Parallel `ForkJoinPool` Engine** | `ParallelWebCrawler` with `RecursiveAction` subtasks | Work-stealing concurrency scaled automatically to `Runtime.availableProcessors()` or JSON `parallelism` |
| 🔒 **Lock-Free Thread Safety** | `ConcurrentHashMap.newKeySet()` & atomic `counts.merge()` | Eliminates duplicate page fetches, race conditions, and double-counted word frequencies across worker threads |
| ⏱️ **Dynamic Proxy Method Profiler** | `Proxy.newProxyInstance` + `@Profiled` + `ProfilingMethodInterceptor` | Measures aggregated nanosecond/millisecond execution durations across threads without polluting business logic |
| 🧩 **Guice Strategy Selection** | `WebCrawlerModule` + `Multibinder<WebCrawler>` | Dynamically selects `ParallelWebCrawler` vs. `SequentialWebCrawler` via `parallelism` or `implementationOverride` |
| 📊 **Functional Stream Analytics** | `WordCounts.sort()` with custom 3-tier comparator | Ranks top-K words by frequency (desc), word length (desc), and lexicographical order (asc) in a `LinkedHashMap` |
| 📄 **Declarative JSON I/O** | Jackson `@JsonDeserialize(builder=...)` + `CrawlResultWriter` | Zero-boilerplate config ingestion, regex URL/word filtering, and pretty-printed JSON or stdout output |

<div align="center">
  <img src="https://raw.githubusercontent.com/j-pushkaraj/j-pushkaraj/main/assets/divider.svg" width="100%" alt="" />
</div>

<a id="architecture"></a>
## Concurrent Architecture & Execution Pipeline

```mermaid
flowchart LR
    CLI["WebCrawlerMain (CLI Entry)"] --> Loader["ConfigurationLoader (Jackson JSON)"]
    Loader --> Guice["Guice Injector (WebCrawlerModule + ProfilerModule)"]
    Guice --> Proxy["Dynamic Proxy Wrapper (@Profiled Interceptor)"]
    Proxy -->|parallelism > 1| FJP["ParallelWebCrawler (ForkJoinPool)"]
    Proxy -->|parallelism = 1| Seq["SequentialWebCrawler (Legacy)"]
    FJP -->|Fork RecursiveAction Tasks| Parser["PageParserImpl (Jsoup HTML Parser)"]
    Seq --> Parser
    Parser -->|Discovered Links| FJP
    Parser -->|Atomic Merge| Map["ConcurrentHashMap (Word Counts + Visited Set)"]
    Map --> Sort["WordCounts Stream Sorter (Top-K)"]
    Sort --> Writer["CrawlResultWriter (JSON File / Stdout)"]
    Proxy -->|Record Durations| Prof["ProfilerImpl (RFC-1123 Trace Report)"]

    style CLI fill:#0f172a,stroke:#64748b,stroke-width:1.5px,color:#f8fafc
    style Loader fill:#111827,stroke:#818cf8,stroke-width:1.5px,color:#f8fafc
    style Guice fill:#1e293b,stroke:#94a3b8,stroke-width:1.5px,color:#f8fafc
    style Proxy fill:#0b1120,stroke:#38bdf8,stroke-width:1.5px,color:#f8fafc
    style FJP fill:#171c2b,stroke:#a5b4fc,stroke-width:1.5px,color:#f8fafc
    style Seq fill:#0f172a,stroke:#64748b,stroke-width:1.5px,color:#f8fafc
    style Parser fill:#111827,stroke:#818cf8,stroke-width:1.5px,color:#f8fafc
    style Map fill:#1e293b,stroke:#94a3b8,stroke-width:1.5px,color:#f8fafc
    style Sort fill:#0b1120,stroke:#38bdf8,stroke-width:1.5px,color:#f8fafc
    style Writer fill:#171c2b,stroke:#a5b4fc,stroke-width:1.5px,color:#f8fafc
    style Prof fill:#0f172a,stroke:#64748b,stroke-width:1.5px,color:#f8fafc
```

<div align="center">
  <img src="https://raw.githubusercontent.com/j-pushkaraj/j-pushkaraj/main/assets/divider.svg" width="100%" alt="" />
</div>

<a id="configuration"></a>
## Configuration Schema & Sample Outputs

### JSON Configuration Parameters (`CrawlerConfiguration`)

| Field | Type | Default | Description |
| :--- | :---: | :---: | :--- |
| `startPages` | `string[]` | `[]` | Deduplicated list of seed URLs to start crawling |
| `ignoredUrls` | `regex[]` | `[]` | Regular expressions for URLs the crawler must skip |
| `ignoredWords` | `regex[]` | `[]` | Regular expressions for stop-words / short tokens excluded from counts |
| `parallelism` | `int` | `-1` (CPU cores) | Worker threads (`1` → sequential; `< 1` → all available CPU cores) |
| `implementationOverride` | `string` | `""` | Fully qualified `WebCrawler` class name to force a specific strategy |
| `maxDepth` | `int` | `0` | Maximum link hop depth from `startPages` |
| `timeoutSeconds` | `int` | `1` | Soft deadline in seconds before halting further link traversal |
| `popularWordCount` | `int` | `0` | Number of top-ranked words included in `CrawlResult` |
| `profileOutputPath` | `string` | `""` (stdout) | Output path where profiler metrics are appended |
| `resultPath` | `string` | `""` (stdout) | Output path where crawl JSON results are written |

### Sample Config (`sample_config.json`) & Outputs

<table>
<tr>
<th>Configuration Input</th>
<th>Crawl Result (<code>crawlResults.json</code>)</th>
</tr>
<tr>
<td>

```json
{
  "startPages": ["https://openlibrary.org/"],
  "ignoredUrls": [
    "https://openlibrary.org/about.*",
    "https://openlibrary.org/people.*"
  ],
  "ignoredWords": ["^.{1,3}$"],
  "parallelism": 4,
  "maxDepth": 2,
  "timeoutSeconds": 5,
  "popularWordCount": 5,
  "profileOutputPath": "profileData.txt"
}
```

</td>
<td>

```json
{
  "wordCounts": {
    "books": 142,
    "library": 98,
    "author": 76,
    "reading": 44,
    "science": 39
  },
  "urlsVisited": 15
}
```

**Profiler Trace (`profileData.txt`):**
```text
Run at Thu, 18 Jun 2026 10:18:10 GMT
com.udacity.webcrawler.ParallelWebCrawler#crawl took 0m 7s 844ms
com.udacity.webcrawler.parser.PageParserImpl#parse took 0m 7s 839ms
```

</td>
</tr>
</table>

<div align="center">
  <img src="https://raw.githubusercontent.com/j-pushkaraj/j-pushkaraj/main/assets/divider.svg" width="100%" alt="" />
</div>

<a id="modules-tests"></a>
## Core Packages & Test Coverage Matrix (29 JUnit 5 Tests)

The Surefire runner executes `WebCrawlerTest` dynamically against **both** `SequentialWebCrawler` and `ParallelWebCrawler` using local HTML fixtures in `src/test/data/` (including cyclic infinite-loop graphs).

| Package / Test Suite | Tests | Key Responsibilities Verified |
| :--- | :---: | :--- |
| `WebCrawlerTest` | **13** | Depth bounds, timeout deadlines, regex URL/word filtering, cycle detection (`infinite-loop.html`), and top-K counts across both crawler engines |
| `ProfilerImplTest` | **7** | Dynamic proxy creation, `@Profiled` validation, exception propagation, multi-method duration aggregation, and file append formatting |
| `WordCountsTest` | **2** | Frequency-first, length-second, alphabetical-third tie-breaker ordering and top-N truncation |
| `ConfigurationLoaderTest` | **2** | Jackson JSON deserialization, defaults, optional fields, and non-closing reader behavior |
| `PageParserImplTest` | **2** | Jsoup DOM text tokenization, link extraction, and ignored-word pattern exclusion |
| `ParallelWebCrawlerTest` | **1** | Multi-threaded `ForkJoinPool` concurrency verification |
| `SequentialWebCrawlerTest` | **1** | Single-threaded baseline crawler verification |
| `CrawlResultWriterTest` | **1** | Pretty-printed JSON serialization without prematurely closing caller `Writer` |

<div align="center">
  <img src="https://raw.githubusercontent.com/j-pushkaraj/j-pushkaraj/main/assets/divider.svg" width="100%" alt="" />
</div>

<a id="tech-stack"></a>
## Technology Stack

| Layer | Technology | Purpose |
| :--- | :--- | :--- |
| **Runtime & Concurrency** | ![Java 17](https://img.shields.io/badge/Java-17_ForkJoinPool-1E293B?logo=openjdk&style=flat-square&labelColor=090A0F&logoColor=E2E8F0) | `ForkJoinPool`, `RecursiveAction`, `ConcurrentHashMap`, Stream API, Dynamic Proxies |
| **Dependency Injection** | ![Google Guice](https://img.shields.io/badge/Google_Guice-5.1.0-1E293B?logo=google&style=flat-square&labelColor=090A0F&logoColor=E2E8F0) | Modular wiring, `@Qualifier` annotations, and `Multibinder` strategy selection |
| **JSON Serialization** | ![Jackson](https://img.shields.io/badge/Jackson-2.13.3-1E293B?logo=json&style=flat-square&labelColor=090A0F&logoColor=E2E8F0) | Builder-based configuration parsing & crawl result serialization |
| **HTML Parsing** | ![Jsoup](https://img.shields.io/badge/Jsoup-1.14.3-1E293B?logo=html5&style=flat-square&labelColor=090A0F&logoColor=E2E8F0) | Robust HTML fetching, DOM text extraction, and hyperlink resolution |
| **Testing & Assertions** | ![JUnit 5](https://img.shields.io/badge/JUnit_5.8.2-Truth_1.1.3-1E293B?logo=junit5&style=flat-square&labelColor=090A0F&logoColor=E2E8F0) | Fluent assertions with Google Truth & parameterized crawler test suites |
| **Build & Packaging** | ![Maven](https://img.shields.io/badge/Maven-Assembly_Fat_JAR-1E293B?logo=apachemaven&style=flat-square&labelColor=090A0F&logoColor=E2E8F0) | Builds executable `target/udacity-webcrawler-1.0.jar` with all dependencies |

<div align="center">
  <img src="https://raw.githubusercontent.com/j-pushkaraj/j-pushkaraj/main/assets/divider.svg" width="100%" alt="" />
</div>

<a id="getting-started"></a>
## Getting Started

### Prerequisites
- **Java JDK 17+**
- **Apache Maven 3.6.3+**

### 1. Clone the Repository
```bash
git clone https://github.com/j-pushkaraj/UdaciSearch.git
cd UdaciSearch
```

### 2. Run All 29 JUnit 5 Tests
```bash
mvn clean test
```

### 3. Build the Executable Fat JAR
```bash
mvn clean package
```
Produces `target/udacity-webcrawler-1.0.jar` with `Main-Class: com.udacity.webcrawler.main.WebCrawlerMain`.

### 4. Run the Crawler

**Parallel Crawler (Default `ForkJoinPool`):**
```bash
java -classpath target/udacity-webcrawler-1.0.jar \
  com.udacity.webcrawler.main.WebCrawlerMain \
  src/main/java/com/udacity/webcrawler/main/config/sample_config.json
```

**Sequential Crawler (Legacy Override):**
```bash
java -classpath target/udacity-webcrawler-1.0.jar \
  com.udacity.webcrawler.main.WebCrawlerMain \
  src/main/java/com/udacity/webcrawler/main/config/sample_config_sequential.json
```

<div align="center">
  <img src="https://raw.githubusercontent.com/j-pushkaraj/j-pushkaraj/main/assets/divider.svg" width="100%" alt="" />
</div>

<a id="structure"></a>
## Project Structure

```text
UdaciSearch/
├── pom.xml                                            # Maven POM (Java 17, Guice, Jackson, Jsoup, Fat JAR)
├── src/
│   ├── main/java/com/udacity/webcrawler/
│   │   ├── WebCrawler.java                            # Core crawler interface (@Profiled crawl method)
│   │   ├── ParallelWebCrawler.java                    # ForkJoinPool RecursiveAction implementation
│   │   ├── SequentialWebCrawler.java                  # Legacy single-threaded implementation
│   │   ├── WebCrawlerModule.java                      # Guice DI module & strategy selection
│   │   ├── WordCounts.java                            # Functional Stream API 3-tier word sorter
│   │   ├── json/
│   │   │   ├── CrawlerConfiguration.java              # Immutable JSON-deserialized config + Builder
│   │   │   ├── ConfigurationLoader.java               # Jackson JSON loader
│   │   │   ├── CrawlResult.java                       # Immutable crawl summary model
│   │   │   └── CrawlResultWriter.java                 # JSON file & stdout writer
│   │   ├── main/
│   │   │   ├── WebCrawlerMain.java                    # CLI entry point
│   │   │   └── config/
│   │   │       ├── sample_config.json                 # Parallel crawl configuration
│   │   │       └── sample_config_sequential.json      # Sequential override configuration
│   │   ├── parser/                                    # PageParser, PageParserImpl (Jsoup), ParserModule
│   │   └── profiler/                                  # @Profiled, ProfilerImpl, ProfilingMethodInterceptor, ProfilingState
│   └── test/
│       ├── data/                                      # Local HTML & cyclic infinite-loop fixtures
│       └── java/com/udacity/webcrawler/               # 8 JUnit 5 + Google Truth test suites (29 tests)
└── README.md
```

<div align="center">
  <img src="https://raw.githubusercontent.com/j-pushkaraj/j-pushkaraj/main/assets/divider.svg" width="100%" alt="" />
</div>

## Author & License

<div align="center">

Crafted with ❤️ by **[Pushkaraj Joshi](https://github.com/j-pushkaraj)**

[![GitHub Profile](https://img.shields.io/badge/GitHub-j--pushkaraj-1E293B?logo=github&style=flat-square&labelColor=090A0F&logoColor=E2E8F0)](https://github.com/j-pushkaraj)

<br/>

<img src="https://raw.githubusercontent.com/j-pushkaraj/j-pushkaraj/main/assets/footer.svg" width="100%" alt="Footer Wave" />
</div>
