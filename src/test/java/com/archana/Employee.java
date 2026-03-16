package com.archana;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Employee extends Base{
    @Test
    public void Emp(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        wait.until(ExpectedConditions.urlContains("dashboard"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Buzz']")));
        driver.findElement(By.xpath("//span[text()='Buzz']")).click();
        wait.until(ExpectedConditions.urlContains("buzz"));
        Assert.assertTrue(driver.getCurrentUrl().contains("buzz"),"Buzz page did NOT load");

    }

}
