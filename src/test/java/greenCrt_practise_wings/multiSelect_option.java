package greenCrt_practise_wings;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class multiSelect_option {
	
	static WebDriver driver ;

	public static void main(String[] args) {
		
		
		 driver = new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
			driver.manage().window().maximize();
			driver.get("https://testpages.eviltester.com/styled/basic-html-form-test.html");
			multiSelect();

	}
	
	public static void multiSelect()
	{
		WebElement check1=driver.findElement(By.xpath("(//input[@type=\"checkbox\"])[1]"));
		
		check1.click();
		
		WebElement option = driver.findElement(By.xpath("//select[@multiple=\"multiple\"]"));
		List<WebElement> options = option.findElements(By.tagName("option"));
		
		Actions action=new Actions(driver);
		action.keyDown(Keys.CONTROL).click(options.get(2)).click(options.get(3)).build().perform();
		
		driver.quit();
		
	}

}
