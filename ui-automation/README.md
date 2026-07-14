# ParaBank Java Selenium UI Automation

## Purpose

This project contains Java Selenium UI tests for core ParaBank workflows using JUnit 5 and the Page Object Model.

## Prerequisites

- Java 17 or newer
- Maven
- Google Chrome
- Network access to ParaBank and Maven dependency sources

## Setup

Run all commands from the `ui-automation` directory. Create your local configuration from the safe template:

```bash
cd ui-automation
cp .env.example .env
```

Edit `.env` and set these three keys:

```dotenv
BASE_URL=https://parabank.parasoft.com/parabank/index.htm
DEFAULT_USERNAME=replace_with_your_username
DEFAULT_PASSWORD=replace_with_your_password
```

The transfer test user must have at least two accounts so the test can select distinct source and destination accounts.

> **Credential safety:** Never commit or submit `.env`. The ignore rule only protects files that are not already tracked. If credentials have already been tracked, the repository owner must untrack/remove them as appropriate and rotate the exposed credentials.

## Run the Tests

From `ui-automation`, run:

```bash
mvn test
```

## Tests Covered

- Valid login
- Invalid login
- Register new customer
- Open new account
- Transfer funds

Registration, opening an account, and transferring funds mutate the shared ParaBank demo state. Use disposable demo data and do not assume repeated runs start from identical state.

## HTML Report

The normal test run writes Surefire results under `target/surefire-reports/`. To generate the configured HTML report, run this from `ui-automation`:

```bash
mvn site
```

Open the generated report at `target/site/surefire-report.html`.

## Screenshot Evidence

Screenshots are saved to `target/screenshots/`. Copy selected evidence to `../screenshots/` before final submission.
