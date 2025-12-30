Test Cases
1. Get List of Users (GET)
   Purpose: Verify that the system correctly returns a list of users for a specific page.


2. Create New User (POST)
   Purpose: Verify that a new user can be created with a name and job.


⚙️ Project Setup
Prerequisites
Java 22 (or 17+)
Maven 3.8+
Git

How to Run Tests
1. Run all tests
   mvn clean test

2. Generate HTML Report
# Run tests and generate report
mvn surefire-report:report

# Generate report from the last test run without re-running tests
mvn -DskipTests=true surefire-report:report

3. Open Report
The report will be generated in the target/site/ directory.

start target/site/surefire-report.html
