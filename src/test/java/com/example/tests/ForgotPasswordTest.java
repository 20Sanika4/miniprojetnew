package com.example.tests;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ForgotPasswordTest extends BaseTest {
	public void pause(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }


    @Test
    public void testForgotPasswordAlert() {
    	 driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
         pause(1000);

         driver.findElement(By.partialLinkText("Forgot")).click();
         pause(2000); // Wait to see the transition to the next page

         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
         WebElement nextBtn = wait.until(ExpectedConditions.elementToBeClickable(By.name("next")));
         nextBtn.click();
         pause(2000); // Wait to see the alert

         Alert alert = wait.until(ExpectedConditions.alertIsPresent());
         System.out.println("Forgot password Alert captured: " + alert.getText());
         alert.accept();
         pause(1000);
         driver.navigate().back();
         pause(1000);
    }
}
