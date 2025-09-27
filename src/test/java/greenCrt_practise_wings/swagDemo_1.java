package greenCrt_practise_wings;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class swagDemo_1 {
	static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 driver = new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
			driver.manage().window().maximize();
			driver.get("https://www.saucedemo.com/");
			Login();
			clickOnAddToCart();
			
	}
	
	public static void Login()
	{
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		
	
		
		
		
		Alert alert=driver.switchTo().alert();
		alert.accept();
		

		
		
		
		
	}
	
	public static void clickOnAddToCart()
	{
		////button[text()='Add to cart']
		
		
		//div[text()='Sauce Labs Backpack']/following::button[1]
		
		WebElement se=driver.findElement(By.cssSelector(".product_sort_container"));
	Select s=new Select(se);
		s.selectByVisibleText("Name (Z to A)");
		

		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Add to cart']")));
		
		List<WebElement> ProductNamelist=driver.findElements(By.cssSelector(".inventory_item_name "));
		
		for(int i=0;i<ProductNamelist.size();i++)
		{
			String productName =ProductNamelist.get(i).getText();
			if(ProductNamelist.contains(productName))
			{
				driver.findElements(By.xpath("//button[text()='Add to cart']")).get(i).click();
			}
		}
		
		
		//driver.findElement(By.xpath("//button[text()='Add to cart']")).click();
		
	}
	


}
