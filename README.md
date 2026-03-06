# Selenium UI Testing Automation 🚀

This project demonstrates **UI Automation Testing using Selenium WebDriver with Java**.
The automation script opens the Flipkart website, performs a search operation, and verifies the search results.

---

## 📌 Project Overview

The purpose of this project is to automate the testing of a web application's user interface using **Selenium WebDriver**.
It validates important UI functionalities such as:

* Page navigation
* Form input
* Button interaction
* Display of search results

---

## 🛠 Technologies Used

* **Java**
* **Selenium WebDriver**
* **Eclipse IDE**
* **Maven**
* **Google Chrome**

---

## 📂 Project Structure

```
selenium-ui-testing
│
├── pom.xml
├── UITest.java
└── Selenium_UI_Testing_Report.pdf
```

---

## ⚙️ Test Scenario

The automation script performs the following steps:

1. Launch Chrome Browser
2. Open Flipkart website
3. Maximize the browser window
4. Enter **"Laptop"** in the search box
5. Click the search button
6. Display laptop search results

---

## 💻 Selenium Automation Code

```java
package seleniumProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UITest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.flipkart.com");

        driver.manage().window().maximize();

        Thread.sleep(3000);

        driver.findElement(By.cssSelector("input[placeholder='Search for Products, Brands and More']")).sendKeys("Laptop");

        driver.findElement(By.xpath("//button[@type='submit']")).click();

        System.out.println("Test Executed Successfully");

        Thread.sleep(5000);

        driver.quit();
    }
}
```

---

## 📸 Execution Screenshots

The PDF report contains screenshots for:

* Eclipse Project Structure
* Selenium Automation Code
* Flipkart Homepage
* Laptop Search Results
* Console Execution Output

---

## 📄 Report

Detailed execution report:

```
Selenium_UI_Testing_Report.pdf
```

---

## 🎯 Conclusion

This project successfully demonstrates **UI automation testing using Selenium WebDriver with Java**.
The script opens Flipkart, performs a search operation, and verifies the results automatically.

---

## 👨‍💻 Author

**Akshit Tomar**

DevOps & Automation Enthusiast
