package com.practise.greenMarket.greenCart_Project1;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class greenCart_First {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.manage().window().maximize();
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		
		String[] vegesNames= {"Carrot","Beans","Tomato"};
		
		// //button[text()='ADD TO CART']
		
		List<WebElement> productNames = driver.findElements(By.cssSelector("h4.product-name"));
		
		for(int i=0;i<productNames.size();i++)
		{
			
			  List list = Arrays.asList(vegesNames);
			String[] name = productNames.get(i).getText().split("-");
			String formatedName = name[0].trim();
			
			if(list.contains(formatedName)) {
				driver.findElements(By.xpath("//button[text()='ADD TO CART']")).get(i).click();
				
			}
		}

	}

}
