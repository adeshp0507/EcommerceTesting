package com.practise.greenMarket.greenCart_Project1;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WindowHandles3 {
	static WebDriver driver;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.manage().window().maximize();
		
		driver.get("https://www.seleniumeasy.com/");
		WindowHandles3.clickOnText();
		WindowHandles3.clickOnVisitWebSiteButton();
		
		
	}
	
	public static void clickOnText()
	{
		WebElement frame=driver.findElement(By.xpath("//div[@id=\"relatedLinks\"]/iframe"));
		driver.switchTo().frame(frame);
		driver.findElement(By.xpath("//span[contains(text(),'Selenium Testing')]")).click();
		
		
	}
	
	public static void clickOnVisitWebSiteButton()
	{
		
		//visitWebSite BUtton
		driver.findElement(By.xpath("(//a[@class='i_ a si21']/span)[1]")).click();
		
		Set<String> handle=driver.getWindowHandles();
		Iterator<String> it=handle.iterator();
		String parent=it.next();
		String child=it.next();
		
		ArrayList<String> windows=new ArrayList<>(handle);
		driver.switchTo().window(windows.get(1));
		
		driver.switchTo().window(child);
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(5));
		
		WebElement button=driver.findElement(By.xpath("(//a[@role=\"button\"]/span)[1]"));
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[@role=\"button\"]/span)[1]")));
		
		button.click();
	}
	
	public static void windoeHandle()
	{
		Set<String> handle=driver.getWindowHandles();
		Iterator<String> it=handle.iterator();
		String parent=it.next();
		String child=it.next();
		String child1=it.next();
		
		driver.switchTo().window(child1);
	}
	
	


}
