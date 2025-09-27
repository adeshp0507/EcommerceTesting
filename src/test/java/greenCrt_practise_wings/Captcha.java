package greenCrt_practise_wings;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Captcha {
	
	
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		    driver = new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
			driver.manage().window().maximize();
			driver.get("https://www.irctc.co.in/nget/train-search");
			
			 register();

	}
	
	public  static void register() throws InterruptedException
	{
		driver.findElement(By.xpath("//a[text()=' LOGIN ']")).click();
		
		
		Thread.sleep(2000);
		
		
		driver.findElement(By.xpath("//input[@placeholder=\"User Name\"]")).sendKeys("Adesh");
		
		driver.findElement(By.xpath("//input[@placeholder=\"Password\"]")).sendKeys("Adesh@123");
		
		Thread.sleep(10000);
		
		//driver.findElement(By.id("captcha")).sendKeys("1234");
		
		driver.findElement(By.xpath("//label[contains(text(),'Login & Booking')]")).click();
		
		driver.findElement(By.xpath("(//button[@type=\"submit\"])[2]")).click();
		
		
		
		
		
		
		
		
		
	}

}
