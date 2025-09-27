package greenCrt_practise_wings;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class window_DemoQA {
	static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/browser-windows");
		handleWindow();
	}
	
	public static void handleWindow()
	{
		JavascriptExecutor js= (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,300)");
		
		driver.findElement(By.id("windowButton")).click();
		
		
		Set<String> handle=driver.getWindowHandles();
		Iterator<String> it=handle.iterator();
		String parent=it.next();
		String child=it.next();
		
		driver.switchTo().window(child);
		
		System.out.println(driver.findElement(By.id("sampleHeading")).getText());
		
		driver.switchTo().window(parent);
		
		driver.findElement(By.id("tabButton")).click();
		
		driver.switchTo().window(child);
		
		System.out.println(driver.findElement(By.id("sampleHeading")).getText());
		
		
	}

}
