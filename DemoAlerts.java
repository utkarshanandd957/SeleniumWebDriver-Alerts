package com.AlertsTestDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import utility.Helper;

public class DemoAlerts {
	@Test
	public void TestPopUps() throws Exception {
		WebDriver driver = Helper.startBrowser("GC");
		driver.get("https://ksrtc.in/login");
		driver.findElement(By.xpath("//div[@class='btn payee']")).click();
		Thread.sleep(5000);
		
		Alert alert = driver.switchTo().alert();
		System.out.println(alert.getTest());
	}

}
