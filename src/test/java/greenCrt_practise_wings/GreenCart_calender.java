package greenCrt_practise_wings;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GreenCart_calender {

	static WebDriver driver;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");

		
		clickOnTopDeals();
		handling_Calender();
	}
	
	public static void clickOnTopDeals()
	{
		driver.findElement(By.xpath("//a[text()='Top Deals']")).click();
		
		Set<String> handle=driver.getWindowHandles();
		ArrayList<String> list=new ArrayList<>(handle);
		
		driver.switchTo().window(list.get(1));
		
		System.out.println(driver.getTitle()+"first window title");
		

//	 handle=driver.getWindowHandles();
//		 list=new ArrayList<>(handle);
//		
//		driver.switchTo().window(list.get(0));
//		System.out.println(driver.getTitle()+"zero window title");
		
		
		}
	
	public static void handling_Calender()
	{
		
		String year="2021";
		//String month="4";
		int month=4;
		int date=12;
		
		driver.findElement(By.cssSelector(".react-date-picker__wrapper")).click();
		driver.findElement(By.cssSelector(".react-calendar__navigation__label")).click();
		driver.findElement(By.cssSelector(".react-calendar__navigation__label")).click();
		
		driver.findElement(By.xpath("//button[text()='"+year+"']")).click();
		//driver.findElement(By.xpath("//abbr[text()='"+month+"']")).click();
		
		driver.findElements(By.cssSelector(".react-calendar__year-view__months__month")).get(month).click();
		
		//driver.findElements(By.cssSelector(".react-calendar__year-view__months__month")).get(Integer.parseInt(month)-1).click();
		driver.findElement(By.xpath("//abbr[text()='"+Integer.toString(date)+"']")).click();
		
		
		
		
		
		
		
		
		
		
		
		
		
//		driver.findElement(By.tagName("a")).click();
//		Set<String> handle=driver.getWindowHandles();
//		ArrayList<String> list=new ArrayList<>(handle);
//		
//		driver.switchTo().window(list.get(2));
//		System.out.println(driver.getTitle());
	}

}
