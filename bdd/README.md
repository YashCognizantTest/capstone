# ParaBank BDD — Cucumber Java

This Maven project tests valid and invalid ParaBank login behavior with Cucumber, Selenium WebDriver, and JUnit 4.

## Coverage

- One tagged regular Scenario for a successful login
- One tagged Scenario Outline with three invalid-login examples
- Explicit Given, When, and Then steps in both scenario types
- HTML and JSON Cucumber reports generated under `target/cucumber-reports/`

The suite was verified locally on 2026-07-13 with 4/4 scenario instances passing and no failures, errors, or skipped tests. Capture requirements and the current top-level evidence inventory are maintained in `../screenshots/README.md`; verify the live folder before packaging.

## Prerequisites

- Java 17 or newer
- Maven 3.9 or newer
- Google Chrome with a graphical desktop session
- Network access to `https://parabank.parasoft.com`
- A disposable valid ParaBank test account

## Configure Credentials

Environment variables are recommended.

macOS/Linux:

```bash
export PARABANK_USERNAME="your_valid_username"
export PARABANK_PASSWORD="your_valid_password"
```

Windows PowerShell:

```powershell
$env:PARABANK_USERNAME="your_valid_username"
$env:PARABANK_PASSWORD="your_valid_password"
```

Alternatively, copy `.env.example` to `.env` and replace the placeholder values. `.env` is ignored and must not be committed or included in the submission ZIP.

## Run

Run Maven from this `bdd` directory:

```bash
mvn clean test
```

A successful run should finish with:

```text
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

Generated reports:

- `target/surefire-reports/runner.TestRunner.txt`
- `target/surefire-reports/TEST-runner.TestRunner.xml`
- `target/cucumber-reports/cucumber.html`
- `target/cucumber-reports/cucumber.json`

## Evidence Capture Checklist

Capture the successful work-laptop terminal result without exposing credentials and save it as:

```text
../screenshots/bdd_cucumber_pass.png
```
