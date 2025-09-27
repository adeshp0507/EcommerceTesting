package greenCrt_practise_wings;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedFrames_DemoQA {
	static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/nestedframes");
		handleNestedFrames();
		

	}
	
	public static void handleNestedFrames()
	{
		System.out.println(driver.getTitle());
		
		driver.switchTo().frame(driver.findElement(By.id("frame1")));  //parent frame
		driver.switchTo().frame(0);  //child frame
		
		String innerText = driver.findElement(By.tagName("p")).getText();
		System.out.println(innerText);
		
		driver.switchTo().parentFrame();
		driver.switchTo().defaultContent();
		
		
		
	}

}
