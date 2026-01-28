package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class HelperMethods {

    public WebDriver openBrowser(String url) {
        System.out.println("Opening browser for url: " + url);
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(url);
        return driver;
    }
    public void closeBrowser(WebDriver driver) {
        driver.quit();
    }
    public void waitForDuration(WebDriver driver, Long duration) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(duration));
    }
    public void waitForElement(WebDriver driver, WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    List<WebElement> findExceptionPageElements(WebDriver driver) {
        List<WebElement> elements = new ArrayList<>();
        // Find WebElement for the "Selenium WebDriver with Java for beginners program" link using link text and partial link text
        WebElement linkByText = driver.findElement(By.linkText("Selenium WebDriver with Java for beginners program"));
        elements.add(linkByText);
        WebElement linkByPartialText = driver.findElement(By.partialLinkText(" with Java for beginners "));
        elements.add(linkByPartialText);
        // Find WebElements for the input field using tag, class name, XPath, and CSS
        WebElement inputByTag = driver.findElement(By.tagName("input"));
        elements.add(inputByTag);
        WebElement inputByClass = driver.findElement(By.className("input-field"));
        elements.add(inputByClass);
        WebElement inputByXpath = driver.findElement(By.xpath("//input[@class='input-field']"));
        elements.add(inputByXpath);
        WebElement inputByCss = driver.findElement(By.cssSelector("input.input-field"));
        elements.add(inputByCss);
        // Create a list of WebElements for all buttons using tag
        List<WebElement> buttons = driver.findElements(By.tagName("button"));
        elements.addAll(buttons);
        // Identify both buttons, using ID, name, CSS, XPath for each
        WebElement editButtonById = driver.findElement(By.id("edit_btn"));
        elements.add(editButtonById);
        WebElement editButtonByName = driver.findElement(By.name("Edit"));
        elements.add(editButtonByName);
        WebElement editButtonByCss = driver.findElement(By.cssSelector("button#edit_btn"));
        elements.add(editButtonByCss);
        WebElement editButtonByXpath = driver.findElement(By.xpath("//button[@id='edit_btn']"));
        elements.add(editButtonByXpath);
        WebElement addButtonById = driver.findElement(By.id("add_btn"));
        elements.add(addButtonById);
        WebElement addButtonByName = driver.findElement(By.name("Add"));
        elements.add(addButtonByName);
        WebElement addButtonByCss = driver.findElement(By.cssSelector("button#add_btn"));
        elements.add(addButtonByCss);
        WebElement addButtonByXpath = driver.findElement(By.xpath("//button[@id='add_btn']"));
        elements.add(addButtonByXpath);


        return elements;
    }
}
