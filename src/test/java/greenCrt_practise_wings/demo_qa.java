package greenCrt_practise_wings;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class demo_qa {
	
	static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		//form();
		//selectCity();
		select();
		NextPage();
		nextPage2();
	}

	
	public static void form()
	{
		
		driver.findElement(By.id("autosuggest")).click();
		driver.findElement(By.id("autosuggest")).sendKeys("jap");
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		Actions action=new Actions(driver);
		
		action.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).build().perform();
		
		
	}
	
	public static void selectCity()
	{
		
		driver.findElement(By.xpath("//input[@id='ctl00_mainContent_ddl_originStation1_CTXT']")).click();
		driver.findElement(By.xpath("//a[text()=' Amritsar (ATQ)']")).click();
		driver.findElement(By.xpath("(//a[text()=' Chennai (MAA)'])[2]")).click();
		
		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		driver.findElement(By.id("divpaxinfo")).click();
		
		for(int i=0;i<3;i++)
		{
			driver.findElement(By.xpath("//span[@id=\"hrefIncAdt\"]")).click();
		}
		
		
	}
	
	public static void select()
	{
		WebElement option = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		
		Select select=new Select(option);
		select.selectByVisibleText("AED");
		
		driver.findElement(By.xpath("//span[@class=\"right-arrow\"]")).click();
	}
	
	public static void NextPage()
	{
		
		Set<String> handle=driver.getWindowHandles();
		ArrayList<String> tab=new ArrayList<>(handle);
		driver.switchTo().window(tab.get(1));
		

		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("autosuggest")));
		search.click();
		driver.findElement(By.id("autosuggest")).sendKeys("jap");
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		Actions action=new Actions(driver);
		
		action.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).build().perform();
		
		driver.findElement(By.xpath("//a[@class=\"blinkingText\"]")).click();
		
	}
	
	public static void nextPage2()
	{
		
		System.out.println(driver.getTitle());
		
		Set<String> handle=driver.getWindowHandles();
		ArrayList<String> tab=new ArrayList<>(handle);
		driver.switchTo().window(tab.get(2));
		
		System.out.println(driver.getTitle());
		
		Actions action=new Actions(driver);
		
		action.moveToElement(driver.findElement(By.xpath("//a[text()='Upcoming Events']")))
		.moveToElement(driver.findElement(By.xpath("//a[text()='QA Summit Pune']"))).click()
		.build().perform();
		
		
	}
	
	
	
}
