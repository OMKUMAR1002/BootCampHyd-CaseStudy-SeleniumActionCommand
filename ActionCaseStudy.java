//Case Study-In Nopcommerce application click on supports and serivce click on training and count no of images , no of links present in training page.
package com.actioncasestudy.test;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class ActionCaseStudy {
	WebDriver driver;
	int linkCount;
	List<WebElement>list;

	@Test
	public void CaseStudyTest() throws Exception {
		driver = new ChromeDriver();
		driver.navigate().to("https://www.nopcommerce.com/en");
		driver.manage().window().maximize();
		
		WebElement el= driver.findElement(By.xpath("//span[normalize-space()='Support & services']"));
		Actions act = new Actions(driver);
		act.moveToElement(el).build().perform();
		WebElement el2= driver.findElement(By.xpath("//span[normalize-space()='Training']"));
		el2.click();
		
		list = driver.findElements(By.tagName("a"));
		System.out.println("Number of links-"+list.size());
		
		for(int i=0;i<list.size();i++) {
			System.out.println(list.get(i).getText());
		}
		
	}
}



