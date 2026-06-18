# 🕸️ UdaciSearch — Parallel Web Crawler

A high-performance, concurrent Java web crawler built to traverse, parse, and analyze web pages in parallel. The application leverages advanced multi-threading frameworks, dependency injection, and dynamic proxy performance profiling.

---

## 🚀 Key Features

*   **Parallel Crawling Engine (`ForkJoinPool`)**: Recursively forks page-parsing tasks into multiple worker threads, scaling execution concurrently based on available processor cores.
*   **Thread-Safe State Synchronization**: Atomically tracks visited pages and concurrent word merges to prevent double-counting and duplicate downloads.
*   **Dynamic Proxy Method Profiling**: Captures method durations for annotated methods (`@Profiled`) across threads and compiles an aggregated performance execution trace.
*   **Functional Processing**: Computes popular word tiebreaker counts utilizing Java Stream API, lambdas, and method references.
*   **Robust I/O Configuration**: Seamlessly parses crawler settings and serializes outputs in structured JSON format via Jackson.
*   **Dependency Injection**: Modular design using the Google Guice framework to manage object lifetimes and configuration mapping.

---

## 🛠️ Architecture Overview

```mermaid
graph TD
    Main[WebCrawlerMain] -->|Loads JSON Configuration| Config[ConfigurationLoader]
    Main -->|Guice DI| Injector[Dependency Injector]
    Injector -->|Instantiates WebCrawler & Profiler| CrawlerProxy[Profiler Wrapped WebCrawler]
    CrawlerProxy -->|Spawns Parallel Tasks| FJP[ForkJoinPool]
    FJP -->|Processes page| Parser[PageParser]
    Parser -->|Outputs links| FJP
    Parser -->|Atomically Merges Word Counts| Counts[Concurrent Word Map]
    Main -->|Serializes Results| ResultWriter[CrawlResultWriter]
    Main -->|Appends Profiling Metrics| Profiler[ProfilerImpl]
```

---

## 🔧 Installation & Setup

### Prerequisites
*   **Java JDK Version 17**
*   **Apache Maven 3.6.3 or higher**

### 1. Build and Package
Compile the source code and build the fat executable JAR:
```bash
mvn package
```

### 2. Run All Tests
Execute the JUnit 5 functional and concurrency test suites:
```bash
mvn test
```

---

## 💻 Running the Web Crawler

Run the crawler by passing a path to a JSON configuration file. 

### Running the Parallel Crawler (Default)
```bash
java -classpath target/udacity-webcrawler-1.0.jar \
    com.udacity.webcrawler.main.WebCrawlerMain \
    src/main/java/com/udacity/webcrawler/main/config/sample_config.json
```

### Running the Sequential Crawler (Legacy)
```bash
java -classpath target/udacity-webcrawler-1.0.jar \
    com.udacity.webcrawler.main.WebCrawlerMain \
    src/main/java/com/udacity/webcrawler/main/config/sample_config_sequential.json
```

---

## 📄 Configuration Parameters

Customize the crawl by editing your `.json` configuration file:

```json
{
  "startPages": ["https://openlibrary.org/"],
  "ignoredUrls": [
    "https://openlibrary.org/about.*",
    "https://openlibrary.org/people.*"
  ],
  "ignoredWords": ["^.{1,3}$"],
  "parallelism": 4,
  "maxDepth": 3,
  "timeoutSeconds": 5,
  "popularWordCount": 5,
  "profileOutputPath": "profileData.txt",
  "resultPath": "crawlResults.json"
}
```

*   `startPages`: List of starting URLs.
*   `ignoredUrls`: Regular expressions of links to skip.
*   `ignoredWords`: Regex definitions of words excluded from popular counts.
*   `parallelism`: Thread pool limit (defaults to system cores if $< 1$, runs sequentially if $= 1$).
*   `maxDepth`: Crawl depth ceiling.
*   `timeoutSeconds`: Crawl execution time limit.
*   `popularWordCount`: Number of top frequent words to track.
*   `profileOutputPath`: File path for performance metrics (outputs to stdout if empty).
*   `resultPath`: File path for crawler JSON results (outputs to stdout if empty).

---

## 📊 Sample Outputs

### JSON Crawl Results (`crawlResults.json`)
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

### Profiler Report (`profileData.txt`)
```text
Run at Thu, 18 Jun 2026 10:18:10 GMT
com.udacity.webcrawler.ParallelWebCrawler#crawl took 0m 7s 844ms
com.udacity.webcrawler.parser.PageParserImpl#parse took 0m 7s 839ms
```
