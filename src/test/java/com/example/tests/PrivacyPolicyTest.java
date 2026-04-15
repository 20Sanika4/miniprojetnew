package com.example.tests;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PrivacyPolicyTest extends BaseTest {
	public void pause(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void testPrivacyPolicyWindow() {
    	driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
        pause(1000);
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String originalWindow = driver.getWindowHandle();

        WebElement privacyLink = driver.findElement(By.linkText("Privacy Policy"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", privacyLink);
        pause(2000); // Wait to see the scroll happen
        
        js.executeScript("arguments[0].click();", privacyLink);
        pause(3000); // Wait to see the new tab open

        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(originalWindow)) {
                driver.switchTo().window(handle);
                break;
            }
        }

        // Check URL instead of Title for better accuracy
        wait.until(ExpectedConditions.urlContains("policy"));
        String actualUrl = driver.getCurrentUrl();
        System.out.println("Privacy Policy URL: " + actualUrl);
        
        Assert.assertTrue(actualUrl.contains("policy"));
        
        pause(2000); // Stay on the privacy page for 3 seconds so you can see it
        driver.close(); 
        driver.switchTo().window(originalWindow); 
        pause(500);
    }
}
