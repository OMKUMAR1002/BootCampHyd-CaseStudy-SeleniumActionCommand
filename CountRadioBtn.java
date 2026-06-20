package com.actioncasestudy.test;

import java.util.List; 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CountRadioBtn {

	List<WebElement>list;
	WebDriver driver;
    @Test
    public void setup() {
    	driver = new ChromeDriver();
    	driver.navigate().to("https://www.spicejet.com/");
    	driver.manage().window().maximize();
    	driver.findElement(By.xpath("//div[contains(text(),'Family & Friends')]")).click();
		
        List<WebElement> radioButtons = driver.findElements(By.xpath("/html/body/div[2]/div/div/div[1]/div[3]/div[2]/div[6]/div/div[2]/div[2]/div/div[1]/div/div"));
        
        System.out.println("Total Radio Buttons: " + radioButtons.size());
        
		}
    }
   
	

