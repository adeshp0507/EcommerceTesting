package greenCrt_practise_wings;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class greenCart_2 {
	
	static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 driver = new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
			driver.manage().window().maximize();
			driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
			
			click_topDeals();
			searchBox();
			click_onLink();

	}

	public static void click_topDeals()
	{
		System.out.println(driver.getTitle()+"first page");
		driver.findElement(By.xpath("//a[text()='Top Deals']")).click();
		
		//first WindowHandles
		Set<String> handle=driver.getWindowHandles();
		ArrayList<String> windowList=new ArrayList<>(handle);
		driver.switchTo().window(windowList.get(1));
		
		System.out.println(driver.getTitle()+"second page");
	}
	
	public static void searchBox()
	{
		driver.findElement(By.id("search-field")).sendKeys("tomato");
		
		List<WebElement> tableItems=driver.findElements(By.xpath("//table/tbody/tr"));
		
		for(WebElement itmes:tableItems)
		{
			System.out.println(itmes.getText());
		}
	}
	
	public static void click_onLink()
	{
		
		driver.findElement(By.tagName("a")).click();
		Set<String> handle=driver.getWindowHandles();
		ArrayList<String> windowList=new ArrayList<>(handle);
		driver.switchTo().window(windowList.get(2));
		
		System.out.println(driver.getTitle());
		
		driver.switchTo().window(windowList.get(0));
		
		System.out.println(driver.getTitle()+"first page title");
	}
}
