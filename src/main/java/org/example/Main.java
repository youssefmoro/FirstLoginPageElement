package org.example;

import org.openqa.selenium.WebDriver;

public class Main {
    public static void main(String[] args) {
      HelperMethods helperMethods = new HelperMethods();
      WebDriver driver = helperMethods.openBrowser("https://practicetestautomation.com/practice-test-exceptions/");
      helperMethods.waitForDuration(driver, 5L);
      System.out.println(helperMethods.findExceptionPageElements(driver));
      helperMethods.closeBrowser(driver);
    }
}
