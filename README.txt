# 🕵️ Alaska Senate Scraper

This project scrapes information about Alaska State Senators from [akleg.gov](https://www.akleg.gov/senate.php) using **Playwright for Java**.  
It collects data such as senator name, position, district, party, and city, and saves it in a structured JSON file.

---

## 📁 Project Structure

```
akleg-scraper/
├── pom.xml
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── akleg/
│                   └── ScrapeSenators.java
└── senators.json   ← Output file (auto-generated)
```

---

## ⚙️ Prerequisites

Make sure you have the following installed:

| Tool | Minimum Version | Install Command (macOS) |
|------|------------------|--------------------------|
| Java | 17+ | `brew install openjdk@17` |
| Maven | 3.8+ | `brew install maven` |
| Playwright Browsers | Latest | See below |

---

## 🧰 Setup Instructions

### 1. Clone or copy the project
If you copied from another system or repo, ensure all files (including `pom.xml`) are present.

### 2. Install Playwright browsers
Run this once inside your project:
```bash
mvn exec:java -Dexec.mainClass="com.microsoft.playwright.CLI" -Dexec.args="install"
```
This installs Chromium, Firefox, and WebKit browsers required by Playwright.

### 3. Build the project
```bash
mvn clean install
```

---

## ▶️ Running the Scraper

Execute the scraper using Maven:
```bash
mvn exec:java -Dexec.mainClass="com.akleg.ScrapeSenators"
```

This will:
- Launch a headless browser
- Scrape the Alaska Senate page
- Generate a file named `senators.json` in your project root

---

## 📄 Output Format

Example `senators.json`:
```json
[
  {
    "name": "Cathy Giessel",
    "position": "Majority Leader",
    "district": "E",
    "party": "Republican",
    "city": "Anchorage"
  },
  {
    "name": "Bill Wielechowski",
    "position": "Senator",
    "district": "J",
    "party": "Democrat",
    "city": "Anchorage"
  }
]
```

---

## 🧩 Dependencies

Declared in `pom.xml`:
```xml
<dependency>
  <groupId>com.microsoft.playwright</groupId>
  <artifactId>playwright</artifactId>
  <version>1.45.0</version>
</dependency>
```

---

## 🖥️ Notes

- The scraper runs in **headless mode** by default (no browser window).
- If you want to see the browser window, set `headless(false)` in the code.
- Compatible with **macOS, Windows, and Linux**.

---

## 👨‍💻 Author

**Himanshu Singh Purte**  
M.Tech, IIT Delhi  
📧 [your email here]
