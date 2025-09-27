package greenCrt_practise_wings;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames_demoQA {
	
	static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/frames");
		
		driver.switchTo().frame(driver.findElement(By.id("frame1")));
		
		System.out.println(driver.findElement(By.id("sampleHeading")).getText());
		driver.switchTo().defaultContent();
		
		

	}

}
