Overview



This repository contains a Selenium automation framework developed as part of hands-on learning while completing Rahul Shetty’s Selenium Automation course on Udemy.



The framework was implemented step by step by following the course content to gain a deeper understanding of Selenium WebDriver, TestNG, Page Object Model (POM), data-driven testing, and automation framework design.

This project is intended for learning and skill enhancement purposes.



Tech Stack



Language: Java (Java 17)



Automation Tool: Selenium WebDriver



Test Framework: TestNG



Build Tool: Maven



Design Pattern: Page Object Model (POM)



Reporting: Extent Reports



IDE: Eclipse



Project Structure

src/main/java

AbstractComponents



AbstractComponent.java



Contains reusable common methods



Implements waits, navigation helpers, and shared logic across page objects



Resources



ExtentReporterNG.java



Configures Extent Reports for test execution



GlobalData.properties



Stores global configuration values (browser, URLs, etc.)



SumalearningSeleniumFramework.pageobjects



Implements Page Object Model for application pages:



LandingPage.java



ProductCatalog.java



CartPage.java



CheckoutPage.java



ConfirmationPage.java



OrderPage.java



Each page class contains:



Page-specific locators



UI interaction methods



Business logic relevant to the page



src/test/java

Data



DataReader.java



Reads test data from JSON files



PurchaseOrder.json



External test data for data-driven testing



SumalearningSeleniumFramework



StandAlone.java



End-to-end test execution flow



SubmitOrderTest.java



Validates order submission functionality



ErrorValidationsTest.java



Validates negative scenarios and error handling



TestComponents



BaseTest.java



Browser setup and teardown



Common test initialization logic



Listeners.java



TestNG listeners for reporting and failure screenshots



Reports \& Outputs



Extent Report: reports/index.html



Screenshots: Automatically captured on test failure



Test Output: Generated under test-output directory



Key Concepts Practiced



Selenium WebDriver automation



Page Object Model (POM)



Data-driven testing using JSON



TestNG annotations and listeners



Test reporting with Extent Reports



Maven dependency management



Reusable and maintainable test design



Purpose



Strengthen hands-on Selenium automation skills



Understand automation framework components and flow



Practice writing maintainable UI automation tests



Prepare for real-world QA automation projects and interviews



What I Learned



Through building and executing this learning-based Selenium automation framework, I gained practical experience in:



Designing UI automation tests using the Page Object Model (POM) to improve readability, reusability, and maintenance



Implementing a base test layer to centralize browser setup, teardown, and shared test logic



Using TestNG annotations, groups, and listeners to manage test execution flow



Applying explicit waits and reusable utilities to handle synchronization issues effectively



Implementing data-driven testing by reading external test data from JSON files



Generating test execution reports using Extent Reports, including screenshots for failed tests



Structuring a Maven-based automation project with clear separation between test logic, page objects, utilities, and resources



Handling positive and negative test scenarios, including validation of error messages



Understanding how automation frameworks scale and how reusable components reduce duplication



This project helped reinforce automation best practices and improved my confidence in building, maintaining, and executing Selenium UI automation tests in a structured framework.





Disclaimer



This framework was created as a guided learning project by following a Udemy course.

The design and structure are based on course instruction and are used to demonstrate practical understanding of Selenium automation concepts.



Author



Sumalatha Rajendran

Senior QA Lead | Automation \& API Testing | Learning Selenium UI Automation

