package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.time.Duration;

public class Github {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        // Open GitHub login page
        driver.get("https://github.com/login");

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));

        // Enter GitHub username
        driver.findElement(By.id("login_field"))
                .sendKeys("maruthi9963p");

        // Enter incorrect password
        driver.findElement(By.id("password"))
                .sendKeys("WrongPassword12345");

        // Click Sign in
        driver.findElement(By.name("commit")).click();

        // Wait for error message
        WebElement error = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("[role='alert']")));

        System.out.println("Error Message: " + error.getText());

        // Capture screenshot
        TakesScreenshot ts = (TakesScreenshot) driver;

        File source = ts.getScreenshotAs(OutputType.FILE);

        File destination = new File(
                "./Screenshots/GithubWrongPassword.png");

        destination.getParentFile().mkdirs();

        FileUtils.copyFile(source, destination);

        System.out.println("Screenshot captured successfully!");

        driver.quit();
    }
}
