# MTTPP — Rockmark Automated Testing

## Overview

This project was created as part of the MTTPP course assignment.
The goal was to practice basic automated UI testing using Selenium and TestNG on a real webshop.

The tests are written for the website:
https://www.rockmark.hr

They simulate simple user behaviour such as searching for products, navigating through categories, opening product pages, and interacting with the cart.

---

## Technologies Used

* Java
* Selenium WebDriver
* TestNG
* Maven
* IntelliJ IDEA
* Google Chrome

---

## Design
The project follows a simple Page Object Model (POM) structure:
page locators and actions are placed inside `pages/` classes (`HomePage`),
while test logic is inside `tests/`.


---

## Requirements

To run this project you should have installed:

* Java JDK (17 or newer recommended)
* Maven
* Google Chrome browser
* IntelliJ IDEA

ChromeDriver is handled automatically by Selenium Manager.

---

## Getting the Project

Clone the repository:

```sh
git clone https://github.com/Lucija611/rockmark-automated-testing.git
```

Open the project in IntelliJ IDEA and allow Maven to download dependencies.

---

## Running Tests

### From IntelliJ IDEA

1. Open `testng.xml`
2. Right click
3. Select **Run**

### From Terminal

Navigate to project root folder and run:

```sh
mvn test
```

---

## Implemented Test Cases

- **Smoke test**: open homepage and verify page title
- **Search test**: search for a term (`u2`) and verify the title contains the term
- **Category navigation test**: open the menu and navigate to the *books* category
- **Product open test**: open a product from search results
- **Cart test**: add an item to cart from search results and increase quantity

---

## Test Report

After running the tests with Maven:

```sh
mvn clean test
```

You can find the HTML report at target/surefire-reports/index.html

The report shows:
* executed test suites
* pass/fail status
* details

---

## Notes

* Element selectors depend on current website structure and may break if the site changes.
* Some tests include cookie acceptance handling and waits (`Thread.sleep`) to stabilise testing.
