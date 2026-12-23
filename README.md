<div align="center">
  <img src="https://capsule-render.vercel.app/api?type=waving&color=0:172554,50:1d4ed8,100:06b6d4&height=210&section=header&text=UdaciSearch&fontSize=42&fontColor=ffffff&fontAlignY=38&desc=High-Throughput%20Parallel%20Java%20Web%20Crawler%20and%20Dynamic%20Profiler&descAlignY=60&descSize=17&animation=fadeIn" width="100%" alt="UdaciSearch Banner" />
  <p>
    <img src="https://readme-typing-svg.demolab.com?font=JetBrains+Mono&weight=600&size=16&duration=3000&pause=1000&color=38BDF8&center=true&vCenter=true&width=760&height=34&lines=High-Throughput+Parallel+Web+Crawler+on+Java+ForkJoinPool;Google+Guice+Dependency+Injection+and+Dynamic+Proxy+Profiling;Jsoup+HTML+Parsing+and+Jackson+Builder+JSON+Pipelines" alt="Animated Highlights" />
  </p>


  <br/>

  <!-- Tech Stack Badges -->
  <a href="https://openjdk.org/"><img src="https://img.shields.io/badge/Java-17_ForkJoinPool-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 17" /></a>
  <a href="https://github.com/google/guice"><img src="https://img.shields.io/badge/Google_Guice-5.1.0_DI-1d4ed8?style=for-the-badge&logo=google&logoColor=white" alt="Google Guice" /></a>
  <a href="https://github.com/FasterXML/jackson"><img src="https://img.shields.io/badge/Jackson-2.13.3_JSON-06b6d4?style=for-the-badge&logo=json&logoColor=white" alt="Jackson JSON" /></a>
  <a href="https://jsoup.org/"><img src="https://img.shields.io/badge/Jsoup-1.14.3_HTML-0284c7?style=for-the-badge&logo=html5&logoColor=white" alt="Jsoup" /></a>
  <a href="https://junit.org/junit5/"><img src="https://img.shields.io/badge/JUnit_5_%26_Truth-29_Tests-25A162?style=for-the-badge&logo=junit5&logoColor=white" alt="JUnit 5" /></a>
  <a href="https://maven.apache.org/"><img src="https://img.shields.io/badge/Maven-Fat_JAR-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven" /></a>

  <br/>

  <!-- GitHub Dynamic Badges -->
  <a href="https://github.com/j-pushkaraj/UdaciSearch/stargazers"><img src="https://img.shields.io/github/stars/j-pushkaraj/UdaciSearch?style=for-the-badge&color=1d4ed8&logo=github" alt="GitHub Stars" /></a>
  <a href="https://github.com/j-pushkaraj/UdaciSearch/network/members"><img src="https://img.shields.io/github/forks/j-pushkaraj/UdaciSearch?style=for-the-badge&color=06b6d4&logo=github" alt="GitHub Forks" /></a>
  <img src="https://img.shields.io/github/repo-size/j-pushkaraj/UdaciSearch?style=for-the-badge&color=172554&logo=files&logoColor=white" alt="Repo Size" />
  <img src="https://img.shields.io/github/last-commit/j-pushkaraj/UdaciSearch?style=for-the-badge&color=0284c7&logo=git&logoColor=white" alt="Last Commit" />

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
  <img src="https://raw.githubusercontent.com/j-pushkaraj/j-pushkaraj/main/assets/divider.svg?v=3" width="100%" alt="" />
</div>

<a id="overview"></a>
## 🌟 Executive Overview

**UdaciSearch** is a high-throughput, multi-threaded **Java 17** web crawler and word-frequency analytics engine engineered to replace a legacy single-threaded crawler with a scalable **`ForkJoinPool`** work-stealing architecture.

Built around **Google Guice 5.1** dependency injection, **Java Dynamic Proxies** for non-invasive `@Profiled` method timing, **Jackson** builder-based JSON configuration/serialization, and **Jsoup** HTML parsing, UdaciSearch concurrently traverses link graphs under strict depth and deadline budgets while atomically aggregating top-N word counts with deterministic tie-breaking.

<div align="center">
  <img src="https://raw.githubusercontent.com/j-pushkaraj/j-pushkaraj/main/assets/divider.svg?v=3" width="100%" alt="" />
</div>

<a id="features"></a>
## ✨ Key Features Matrix

| Capability | Architectural Highlight | Engineering Benefit |
| :--- | :--- | :--- |
| ⚡ **Parallel `ForkJoinPool` Engine** | `ParallelWebCrawler` with `RecursiveAction` subtasks | Work-stealing concurrency scaled automatically to `Runtime.availableProcessors()` or JSON `parallelism` |
| 🔒 **Lock-Free Thread Safety** | `ConcurrentHashMap.newKeySet()` & atomic `counts.merge()` | Eliminates duplicate page fetches, race conditions, and double-counted word frequencies across worker threads |
| ⏱️ **Dynamic Proxy Method Profiler** | `Proxy.newProxyInstance` + `@Profiled` + `ProfilingMethodInterceptor` | Measures aggregated nanosecond/millisecond execution durations across threads without polluting business logic |
| 🧩 **Guice Strategy Selection** | `WebCrawlerModule` + `Multibinder<WebCrawler>` | Dynamically selects `ParallelWebCrawler` vs. `SequentialWebCrawler` via `parallelism` or `implementationOverride` |
| 📊 **Functional Stream Analytics** | `WordCounts.sort()` with custom 3-tier comparator | Ranks top-K words by frequency (desc), word length (desc), and lexicographical order (asc) in a `LinkedHashMap` |
| 📄 **Declarative JSON I/O** | Jackson `@JsonDeserialize(builder=...)` + `CrawlResultWriter` | Zero-boilerplate config ingestion, regex URL/word filtering, and pretty-printed JSON or stdout output |

<div align="center">
  <img src="https://raw.githubusercontent.com/j-pushkaraj/j-pushkaraj/main/assets/divider.svg?v=3" width="100%" alt="" />
</div>

<a id="architecture"></a>
## 🏗️ Concurrent Architecture & Execution Pipeline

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

    style CLI fill:#172554,stroke:#06b6d4,stroke-width:2px,color:#ffffff
    style Loader fill:#1e3a8a,stroke:#38bdf8,stroke-width:2px,color:#ffffff
    style Guice fill:#1d4ed8,stroke:#60a5fa,stroke-width:2px,color:#ffffff
    style Proxy fill:#0369a1,stroke:#38bdf8,stroke-width:2px,color:#ffffff
    style FJP fill:#0284c7,stroke:#7dd3fc,stroke-width:2px,color:#ffffff
    style Seq fill:#334155,stroke:#94a3b8,stroke-width:2px,color:#ffffff
    style Parser fill:#0e7490,stroke:#22d3ee,stroke-width:2px,color:#ffffff
    style Map fill:#155e75,stroke:#67e8f9,stroke-width:2px,color:#ffffff
    style Sort fill:#1e40af,stroke:#93c5fd,stroke-width:2px,color:#ffffff
    style Writer fill:#0f766e,stroke:#2dd4bf,stroke-width:2px,color:#ffffff
    style Prof fill:#0f172a,stroke:#06b6d4,stroke-width:2px,color:#ffffff
```

<div align="center">
  <img src="https://raw.githubusercontent.com/j-pushkaraj/j-pushkaraj/main/assets/divider.svg?v=3" width="100%" alt="" />
</div>

<a id="configuration"></a>
## 📄 Configuration Schema & Sample Outputs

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
  <img src="https://raw.githubusercontent.com/j-pushkaraj/j-pushkaraj/main/assets/divider.svg?v=3" width="100%" alt="" />
</div>

<a id="modules-tests"></a>
## 🧪 Core Packages & Test Coverage Matrix (29 JUnit 5 Tests)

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
  <img src="https://raw.githubusercontent.com/j-pushkaraj/j-pushkaraj/main/assets/divider.svg?v=3" width="100%" alt="" />
</div>

<a id="tech-stack"></a>
## 🛠️ Technology Stack

| Layer | Technology | Purpose |
| :--- | :--- | :--- |
| **Runtime & Concurrency** | ![Java 17](https://img.shields.io/badge/Java-17_ForkJoinPool-ED8B00?style=flat-square&logo=openjdk&logoColor=white) | `ForkJoinPool`, `RecursiveAction`, `ConcurrentHashMap`, Stream API, Dynamic Proxies |
| **Dependency Injection** | ![Google Guice](https://img.shields.io/badge/Google_Guice-5.1.0-1d4ed8?style=flat-square&logo=google&logoColor=white) | Modular wiring, `@Qualifier` annotations, and `Multibinder` strategy selection |
| **JSON Serialization** | ![Jackson](https://img.shields.io/badge/Jackson-2.13.3-06b6d4?style=flat-square&logo=json&logoColor=white) | Builder-based configuration parsing & crawl result serialization |
| **HTML Parsing** | ![Jsoup](https://img.shields.io/badge/Jsoup-1.14.3-0284c7?style=flat-square&logo=html5&logoColor=white) | Robust HTML fetching, DOM text extraction, and hyperlink resolution |
| **Testing & Assertions** | ![JUnit 5](https://img.shields.io/badge/JUnit_5.8.2-Truth_1.1.3-25A162?style=flat-square&logo=junit5&logoColor=white) | Fluent assertions with Google Truth & parameterized crawler test suites |
| **Build & Packaging** | ![Maven](https://img.shields.io/badge/Maven-Assembly_Fat_JAR-C71A36?style=flat-square&logo=apachemaven&logoColor=white) | Builds executable `target/udacity-webcrawler-1.0.jar` with all dependencies |

<div align="center">
  <img src="https://raw.githubusercontent.com/j-pushkaraj/j-pushkaraj/main/assets/divider.svg?v=3" width="100%" alt="" />
</div>

<a id="getting-started"></a>
## 🚀 Getting Started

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
  <img src="https://raw.githubusercontent.com/j-pushkaraj/j-pushkaraj/main/assets/divider.svg?v=3" width="100%" alt="" />
</div>

<a id="structure"></a>
## 📂 Project Structure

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
  <img src="https://raw.githubusercontent.com/j-pushkaraj/j-pushkaraj/main/assets/divider.svg?v=3" width="100%" alt="" />
</div>

## 👤 Author & License

<div align="center">

Crafted with ❤️ by **[Pushkaraj Joshi](https://github.com/j-pushkaraj)**

[![GitHub Profile](https://img.shields.io/badge/GitHub-j--pushkaraj-1d4ed8?style=for-the-badge&logo=github&logoColor=white)](https://github.com/j-pushkaraj)

<br/>

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:172554,50:1d4ed8,100:06b6d4&height=110&section=footer" width="100%" alt="Footer Wave" />
</div>
