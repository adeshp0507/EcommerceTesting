package com.practise.greenMarket.greenCart_Project1;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class windowsHandling_1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.manage().window().maximize();
		
		driver.get("https://www.seleniumeasy.com/");
		Thread.sleep(2000);
		
		WebElement iframe = driver.findElement(By.id("master-1"));
		
		driver.switchTo().frame(iframe);
		WebElement elemnt = driver.findElement(By.xpath("//span[text()='Automation Selenium']"));
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(elemnt));
		
		
		
		elemnt.click();
		
		driver.switchTo().defaultContent();
		
		//first child window open 
		
		
		 ((JavascriptExecutor) driver).executeScript("window.open('https://www.google.com');");
	       Thread.sleep(2000);
	       
	       Set<String> handle = driver.getWindowHandles();
//			Iterator<String> it = handle.iterator();
//			String parent = it.next();
//			String child = it.next();
	       
//	       Set<String> handle=driver.getWindowHandles();
//	        String PW = (String) handle.toArray()[0];
//	        String CW = (String) handle.toArray()[1];
			
			ArrayList<String> windows=new ArrayList<>(handle);
			driver.switchTo().window(windows.get(1));
			
//	        
	        
	        
			
			
			
			
			
			//driver.switchTo().window(child);
			
	       
	       driver.findElement(By.cssSelector("textarea.gLFyf")).sendKeys("class");
	       
	       Thread.sleep(2000);
	       
	       
	       
	       //third window open
	       
	        
	       ((JavascriptExecutor) driver).executeScript("window.open('https://www.wikipedia.org');");
	        Thread.sleep(2000);
	        
//	        handle = driver.getWindowHandles();
//			 it = handle.iterator();
//		 it.next();
//			it.next();
//		String third = it.next();
	        
	        
//	        handle=driver.getWindowHandles();
//	       String LW=(String) handle.toArray()[2];
	        
	        
//	        
	       // driver.switchTo().window(third);
	        driver.switchTo().window(windows.get(2));
	    
//	        
	        driver.findElement(By.id("searchInput")).sendKeys("selenium");
	        
	        
	        
	        
		
		
		

	}

}
