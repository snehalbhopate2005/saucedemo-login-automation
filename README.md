# Sauce Demo Login Automation (Java + Selenium)

Automated UI login tests for [Sauce Demo](https://saucedemo.com) using **Java** and **Selenium WebDriver**.

## Test Cases Covered
1. **Valid Login (`standard_user`):** Verifies successful login and redirection to the `inventory.html` (Products) page.
2. **Locked Out User (`locked_out_user`):** Verifies login refusal and checks the error message: `"Epic sadface: Sorry, this user has been locked out."`
3. **Invalid Password (`standard_user` + wrong password):** Verifies login refusal and checks the error message: `"Epic sadface: Username and password do not match any user in this service"`

## How to Run
1. Download `LoginTest.java` and open it in **Eclipse IDE** inside a Java Project.
2. Add **Selenium WebDriver JAR files** to the project Build Path (`Build Path -> Configure Build Path -> Libraries -> Add External JARs`).
3. Right-click on `LoginTest.java` and click **Run As -> Java Application**.
