package greenCrt_practise_wings;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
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

public class practisePage {
	static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		   driver = new ChromeDriver();
					driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
					driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(5));
					driver.manage().window().maximize();
					driver.get("https://rahulshettyacademy.com/AutomationPractice/");
					//radioAndAutosuggest();
					selectOne();
					newTab();

	}
	
	public static void radioAndAutosuggest()
	{
		
		driver.findElement(By.xpath("//input[@value=\"radio1\"]")).click();
		
		driver.findElement(By.id("autocomplete")).click();
		driver.findElement(By.id("autocomplete")).sendKeys("indi");
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Actions action=new Actions(driver);
		
		action.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).build().perform();

		
	}
	
	public static void selectOne()
	{
		
		WebElement option = driver.findElement(By.id("dropdown-class-example"));
		Select select=new Select(option);
		
		select.selectByVisibleText("Option2");
		
	}
	
	public static void newTab()
	{
		System.out.println(driver.getTitle());
		driver.findElement(By.xpath("//a[text()='Open Tab']")).click();
		
		Set<String> handle = driver.getWindowHandles();
		ArrayList<String> tab=new ArrayList<>(handle);
		
		driver.switchTo().window(tab.get(1));
		
		System.out.println(driver.getTitle());
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(6));
		WebElement button = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Access all our Courses']")));
		button.click();
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		 wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type=\"text\"]")));
		
	
		
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//input[@type=\"text\"]"))).click().keyDown(Keys.SHIFT)
		.sendKeys("selenium").sendKeys(Keys.ENTER).build().perform();
		
	}

}
