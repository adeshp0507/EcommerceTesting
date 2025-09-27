package com.practise.greenMarket.greenCart_Project1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Actions_class {

	public static void main(String[] args) throws InterruptedException 
	{
		// TODO Auto-generated method stub
		

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.manage().window().maximize();
		
		
//		((JavascriptExecutor) driver).executeScript("window.open('https://www.amazon.com/');");
//	       Thread.sleep(2000);
//	       
//		
//		WebElement e1 = driver.findElement(By.id("nav-link-accountList"));
//		
//		Actions a1=new Actions(driver);
//		
//		a1.moveToElement(e1).build().perform();
		
//		 ((JavascriptExecutor) driver).executeScript("window.open('https://jqueryui.com/droppable/');");
//	       Thread.sleep(2000);
	       
	      // WebElement e1 = driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
		
		driver.get("https://jqueryui.com/droppable/");
	       driver.switchTo().frame( driver.findElement(By.xpath("//iframe[@class='demo-frame']")));
	       
	       WebElement e2 = driver.findElement(By.id("draggable"));
	       WebElement e3 = driver.findElement(By.id("droppable"));
	       
	       Actions a1=new Actions(driver);
	       a1.dragAndDrop(e2, e3).build().perform();
	       
	       driver.switchTo().defaultContent();
	       
	       System.out.println(driver.getTitle());
	       

	}

}
