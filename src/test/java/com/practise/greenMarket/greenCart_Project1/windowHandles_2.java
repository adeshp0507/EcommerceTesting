package com.practise.greenMarket.greenCart_Project1;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class windowHandles_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.manage().window().maximize();
		
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		
		driver.findElement(By.xpath("//*[contains(text(),'Free Access')]")).click();
		
//		Set<String> handle=driver.getWindowHandles();
//		String CW=(String) handle.toArray()[1];
//		
//		driver.switchTo().window(CW);
//		
//		//WebElement element = driver.findElement(By.xpath("//a[text()='mentor@rahulshettyacademy.com']"));
//		
////		WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(5));
////		wait.until(ExpectedConditions.visibilityOf(element));
//		
//		WebDriverWait wait1=new WebDriverWait(driver,Duration.ofSeconds(10));
//		WebElement element = wait1.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='mentor@rahulshettyacademy.com']")));
//		element.click();
//		
//		
//		System.out.println(driver.getTitle());
		
		
		
		Set<String> handle = driver.getWindowHandles();
		
		ArrayList<String> arr=new ArrayList<>(handle);
		
		driver.switchTo().window(arr.get(1));
		System.out.println(driver.getTitle());
		
		
		driver.close();
		driver.switchTo().window(arr.get(0));
		
		System.out.println(driver.getTitle());
		
		
		
	
		
		

	}

}
