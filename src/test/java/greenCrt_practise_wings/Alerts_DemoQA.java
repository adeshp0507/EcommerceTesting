package greenCrt_practise_wings;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class Alerts_DemoQA {
	static WebDriver driver;

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/alerts");
		seeAlertTest();
		apeearafterFiveSecTest();
		

	}


	public static void seeAlertTest() {
		
		driver.findElement(By.id("alertButton")).click();
		driver.switchTo().alert().accept();
		
		
	}
	
	
public static void apeearafterFiveSecTest() {
	driver.findElement(By.id("timerAlertButton")).click();
	
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
	wait.until(ExpectedConditions.alertIsPresent());
	
	Alert alert=driver.switchTo().alert();
	System.out.println(alert.getText());
	alert.accept();
	
	
	
		
	}
}
