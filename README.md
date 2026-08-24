# API Testing Suite Portfolio 🚀

Welcome to my API Automation Testing portfolio project! This repository demonstrates a robust, scalable API testing framework built from scratch to validate the [reqres.in](https://reqres.in/) dummy API.

## 🛠️ Tech Stack
This project leverages industry-standard tools and practices for backend test automation:
- **Language**: Java 11
- **Build Tool**: Maven
- **Test Framework**: TestNG
- **API Client**: REST Assured
- **Reporting**: Allure Reports
- **Validation**: JSON Schema Validator & Hamcrest Matchers

## 📋 Project Objectives
The goal of this project is to showcase modern API test automation methodologies, including:
- **Centralized Configuration**: Utilizing a `BaseConfig` class to manage base URIs and global request/response specifications (avoiding code duplication).
- **CRUD Operations**: End-to-end automation of `GET`, `POST`, `PUT`, and `DELETE` HTTP methods.
- **Advanced Validation**: Asserting status codes, response times, deep JSON body properties, and structural integrity using JSON Schemas.
- **Negative Testing**: Purposefully verifying API behavior when requesting non-existent endpoints or resources (e.g., ensuring a `404 Not Found` is handled gracefully).
- **Defect Management**: Documenting mock bugs discovered during testing in a professional [Defect Tracking Log](./Defect_Tracking_Log.md) to demonstrate my ability to translate technical failures into actionable bug reports.

## ⚙️ How to Run the Tests Locally

1. **Clone the repository**:
   ```bash
   git clone https://github.com/05FireFox/api-testing.git
   cd api-testing
   ```

2. **Execute the Test Suite via Maven**:
   ```bash
   mvn clean test
   ```
   *Note: One test (`testIntentionalFailure`) is purposefully designed to fail in order to demonstrate assertion tracking and reporting for a mock defect.*

## 📊 Viewing the Allure Dashboard

This project is integrated with Allure to provide beautiful, interactive HTML test reports. 

After running the tests (which generates the raw `allure-results`), spin up the local reporting dashboard using:
```bash
mvn allure:serve
```
This will automatically launch the Allure dashboard in your default web browser, allowing you to view pass/fail ratios, timeline execution graphs, and deep-dive logs into the intentional test failure.

---
*Created as a demonstration of Senior QA Automation Engineering practices.*
