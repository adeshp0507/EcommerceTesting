package greenCrt_practise_wings;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Selectable_List {
	static WebDriver driver ;
	
	
@BeforeMethod
	public static void setUp(){
		// TODO Auto-generated method stub
		
		 driver = new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
			driver.manage().window().maximize();
			driver.get("https://demoqa.com/selectable");
			
			
	}

	@Test
	public static void slectAll()
	{
		
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");
		//JavascriptExecutor js = (JavascriptExecutor)driver;
		
		List<WebElement> options=driver.findElements(By.cssSelector(".mt-2"));
		
		for(WebElement option:options)
		{
			option.click();
			
			
		}
		
	}
	
	@Test
	public static void selectGrid()
	{
		
	
		
		driver.findElement(By.id("demo-tab-grid")).click();
		WebElement row=driver.findElement(By.id("row1"));
		
		
		List<WebElement> grids = row.findElements(By.cssSelector(".list-group-item"));
		System.out.println(grids.size());
		
		for(WebElement grid:grids)
		{
			grid.click();
		}
	}
	
	@AfterMethod
	public static void tearDown()
	{
		driver.quit();
	}
}
