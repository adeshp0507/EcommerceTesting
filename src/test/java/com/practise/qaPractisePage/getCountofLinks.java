package com.practise.qaPractisePage;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class getCountofLinks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.manage().window().maximize();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		//print all the links on page
		System.out.println(driver.findElements(By.tagName("a")).size());
		
		//print the links which are present only at the footer
		
		WebElement footer = driver.findElement(By.id("gf-BIG"));
		System.out.println(footer.findElements(By.tagName("a")).size());
		
		//print the links of first column of the footer
		
		WebElement column = footer.findElement(By.xpath("//tbody/tr/td[1]/ul"));
		int count = column.findElements(By.tagName("a")).size();
		System.out.println(count);
		
		//click on each link and open it in anther tab which are presents in column
		
		//to click on each link we should use keys.chord
		
		String clickOperation = Keys.chord(Keys.CONTROL,Keys.ENTER);
		
		for(int i=1;i<count;i++)
		{
			column.findElements(By.tagName("a")).get(i).sendKeys(clickOperation);
		}
		
		//print the titles of each page which are opens
		//for this we need to use windowHandles();
		
		Set<String> handle=driver.getWindowHandles();
		Iterator<String> it=handle.iterator();
		
		while(it.hasNext())
		{
			driver.switchTo().window(it.next());
			System.out.println(driver.getTitle());
		}
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
