package com.practise.greenMarket.greenCart_Project1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.manage().window().maximize();
		
		driver.get("https://the-internet.herokuapp.com/");
		
		driver.findElement(By.xpath("//a[text()='Nested Frames']")).click();
		
		int size = driver.findElements(By.tagName("frame")).size();
		
		System.out.println(size);
		
		WebElement first = driver.findElement(By.name("frame-top"));
		
		driver.switchTo().frame(first);
		

		
		driver.switchTo().frame(driver.findElement(By.xpath("//frame[@name='frame-middle']")));
		
	
		System.out.println(driver.findElement(By.xpath("//div[text()='MIDDLE']")).getText());
		

	}

}
