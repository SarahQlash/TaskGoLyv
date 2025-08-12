package com.golyv;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Navigation extends Page {
    public Navigation(WebDriver driver){
        super(driver);
    }
    // locators

    public static final By searchBox = By.id("APjFqb");




    // Actions
    public void navigateToPage() {
        driver.navigate().to("https://www.google.com");
    }

}
