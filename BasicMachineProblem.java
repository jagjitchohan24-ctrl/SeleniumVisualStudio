package com.bootcamp;

import io.github.bonigarcia.wdm.WebDriverManager;
import java.util.Map;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BasicMachineProblem {

        WebDriver driver;
        WebDriverWait wait;

        @BeforeMethod
        public void setup() {
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                driver.manage().window().maximize();
                wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        }

        @Test
        public void comprehensiveScenario() throws InterruptedException {
                // Phase 1: The Setup & Validation
                driver.get("https://the-internet.herokuapp.com/");
                Assert.assertEquals(driver.getTitle(), "The Internet");

                // Phase 2: The Login
                driver.findElement(By.linkText("Form Authentication")).click();
                Thread.sleep(2000);
                driver.findElement(By.id("username")).sendKeys("tomsmith");
                driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
                Thread.sleep(2000);

                driver.findElement(By.cssSelector("button[type='submit']")).click();
                Thread.sleep(2000);
                WebElement successMessage = driver.findElement(By.id("flash"));
                Assert.assertTrue(successMessage.getText().contains("You logged into a secure area!"));
                Thread.sleep(2000);

                driver.findElement(By.cssSelector("a[href='/logout']")).click();
                Thread.sleep(2000);
                WebElement logoutMessage = driver.findElement(By.id("flash"));
                Assert.assertTrue(logoutMessage.getText().contains("You logged out of the secure area!"));
                Thread.sleep(2000);

                driver.get("https://the-internet.herokuapp.com/");

                // Phase 3: The Dropdown
                driver.findElement(By.linkText("Dropdown")).click();
                WebElement dropdown = driver.findElement(By.id("dropdown"));
                Thread.sleep(2000);
                Select select = new Select(dropdown);
                select.selectByVisibleText("Option 2");
                Assert.assertEquals(select.getFirstSelectedOption().getText(), "Option 2");
                Thread.sleep(2000);
                driver.navigate().back();

                // Phase 4: The Checkboxes
                driver.findElement(By.linkText("Checkboxes")).click();
                Thread.sleep(2000);
                WebElement checkbox1 = driver.findElement(By.xpath("//input[@type='checkbox'][1]"));
                if (!checkbox1.isSelected()) {
                        checkbox1.click();
                }
                WebElement checkbox2 = driver.findElement(By.xpath("//input[@type='checkbox'][2]"));
                Assert.assertTrue(checkbox1.isSelected());
                Assert.assertTrue(checkbox2.isSelected());
                Thread.sleep(2000);
                driver.navigate().back();

                // Phase 5: The Alert
                driver.findElement(By.linkText("JavaScript Alerts")).click();
                Thread.sleep(2000);
                driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
                driver.switchTo().alert().accept();
                WebElement result = driver.findElement(By.id("result"));
                Assert.assertEquals(result.getText(), "You clicked: Ok");
                Thread.sleep(2000);
                driver.navigate().back();

                // Phase 6: The Patience Test
                driver.findElement(By.linkText("Dynamic Loading")).click();
                Thread.sleep(2000);
                driver.findElement(By.linkText("Example 1: Element on page that is hidden")).click();
                driver.findElement(By.xpath("//div[@id='start']/button")).click();
                WebElement helloWorld = wait.until(
                                ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='finish']/h4")));
                Assert.assertEquals(helloWorld.getText(), "Hello World!");
        }

        @AfterMethod
        public void tearDown() {
                if (driver != null) {
                        driver.quit();
                }
        }

}