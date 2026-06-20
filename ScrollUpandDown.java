package com.actioncasestudy.test;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ScrollUpandDown {
	WebDriver driver;

	@Test
	public void Test() throws Exception {
		driver = new ChromeDriver();
		driver.navigate().to("https://www.nopcommerce.com/en");
		driver.manage().window().maximize();
		Thread.sleep(10000);
		((JavascriptExecutor) driver).executeScript("scroll(0,6600)");
		Thread.sleep(6000);
		((JavascriptExecutor) driver).executeScript("scroll(0,-5100)");

		driver.navigate().to("https://www.spicejet.com/");
		Thread.sleep(10000);
		((JavascriptExecutor) driver).executeScript("scroll(0,6600)");
		Thread.sleep(6000);
		((JavascriptExecutor) driver).executeScript("scroll(0,-5100)");

		driver.navigate().to("https://practicetestautomation.com/practice-test-login/");
		Thread.sleep(10000);
		((JavascriptExecutor) driver).executeScript("scroll(0,6600)");
		Thread.sleep(6000);
		((JavascriptExecutor) driver).executeScript("scroll(0,-5100)");

		driver.navigate().to("https://www.spicejet.com/");
		Thread.sleep(10000);
		((JavascriptExecutor) driver).executeScript("scroll(0,6600)");
		Thread.sleep(6000);
		((JavascriptExecutor) driver).executeScript("scroll(0,-5100)");

		driver.navigate().to("https://www.spicejet.com/");
		Thread.sleep(10000);
		((JavascriptExecutor) driver).executeScript("scroll(0,6600)");
		Thread.sleep(6000);
		((JavascriptExecutor) driver).executeScript("scroll(0,-5100)");

	}
}
