package com.practise.greenMarket.greenCart_Project1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class dropdown_1 {

	static WebDriver driver;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		 driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.manage().window().maximize();
		
		driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html?utm_source=chatgpt.com");
	
		
		singleSelect_Test();
		
		multiSelect();
//		
//		WebElement option = driver.findElement(By.id("course"));
//		
//		Select s1=new Select(option);
//		
//		s1.selectByVisibleText("Dot Net");
//		
//		WebElement multi = driver.findElement(By.id("ide"));
//		
//		Select s2=new Select(multi);
//		
//		if(s2.isMultiple())
//		{
//			s2.selectByIndex(1);
//			s2.selectByIndex(2);
//			
//		}else {
//			System.out.println("multuselect is not wokring");
//		}
//		
//		
//		

	}
	
	public static void singleSelect_Test()
	{
		WebElement dropdown1=driver.findElement(By.id("course"));
		
		Select select =new Select(dropdown1);
		try {
			Thread.sleep(4000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		select.selectByIndex(0);
		
		try {
			Thread.sleep(4000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	public static void multiSelect()
	{
		WebElement dropdown=driver.findElement(By.id("ide"));
		
		List<WebElement> options = dropdown.findElements(By.tagName("option"));
		
		Actions action =new Actions(driver);
		action.keyDown(Keys.CONTROL).click(options.get(0)).click(options.get(2)).build().perform();
		
		
	}
	
	

}
