package greenCrt_practise_wings;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ElementToBeClickable_Omayo {

	static WebDriver driver ;
	public static void main(String[] args)  {
		// TODO Auto-generated method stub
		
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/search?q=selenium");
		enterValuesinsearchBox();

	}
	
	public static void enterValuesinsearchBox() 
	{
		
		
	}

}
