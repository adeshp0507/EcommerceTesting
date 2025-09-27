package greenCrt_practise_wings;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class greenCart_1 {
	static WebDriver driver ;
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		
		searchProductandclickbutton();
		click_on_cartbutton();
		enterPromoCodeandclickApply();
		clickOnplaceorder();
		
		
	}
	
	public static void searchProductandclickbutton()
	{
		driver.findElement(By.xpath("//input[@type=\"search\"]")).sendKeys("Cauliflower - 1 Kg");
		
		////button[text()='ADD TO CART']
		
		WebElement button=driver.findElement(By.xpath("//button[text()='ADD TO CART']"));
//		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
//		wait.until(ExpectedConditions.visibilityOf(button));
		
		button.click();
		
		
		
	}
	
	public static void click_on_cartbutton()
	{
		
		driver.findElement(By.xpath("//img[@alt=\"Cart\"]")).click();
		////button[text()='PROCEED TO CHECKOUT']
		WebElement checkoutButton=driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']"));
		//WebDriverWait wait.until(ExpectedConditions.elementToBeClickable(checkoutButton));
		checkoutButton.click();
		

		 WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
      wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".promoCode")));
		
		
	}
	
	public static void enterPromoCodeandclickApply() 
	{
		
		driver.findElement(By.xpath("//input[@class=\"promoCode\"]")).sendKeys("rahulshettyacademy");
		driver.findElement(By.xpath("//button[text()='Apply']")).click();
		
		 WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
       wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".promoInfo")));
     
	
		WebElement text=driver.findElement(By.cssSelector(".promoInfo"));

		System.out.println(text.getText());
		
	}
	
	public static void clickOnplaceorder()
	{
		
		driver.findElement(By.xpath("//button[text()=\"Place Order\"]")).click();
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		WebElement selectoption=driver.findElement(By.tagName("select"));
		
		Select select=new Select(selectoption);
		select.selectByVisibleText("India");
		
		driver.findElement(By.xpath("//input[@type=\"checkbox\"]")).click();
		
		driver.findElement(By.xpath("//button[text()='Proceed']")).click();
	}
	
	
	

}
