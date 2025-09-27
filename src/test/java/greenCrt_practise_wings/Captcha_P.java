package greenCrt_practise_wings;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Captcha_P {
	
	static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		    driver = new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
			driver.manage().window().maximize();
			driver.get("file:///C:/Users/adesh/Downloads/login1.html");
			m1();
	}
	
	public static void m1()
	{
		driver.findElement(By.id("username")).sendKeys("Adesh");
		driver.findElement(By.id("password")).sendKeys("password");
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		String ctext = driver.findElement(By.id("captcha-question")).getText();
		
		String text = ctext.replace("What is", "").replace("?", "").trim();
		
		System.out.println(text);
		
		int result=0;
		
		if(text.contains("+")) {
			
			String[] parts = text.split("\\+");
			int num1=Integer.parseInt(parts[0].trim());
			int num2=Integer.parseInt(parts[1].trim());
			
			System.out.println(num1);
			System.out.println(num2);
			
			result =num1+num2;
			
			
			
		}
		
if(text.contains("-")) {
			
			String[] parts = text.split("\\-");
			int num1=Integer.parseInt(parts[0].trim());
			int num2=Integer.parseInt(parts[1].trim());
			
			System.out.println(num1);
			System.out.println(num2);
			
			result =num1-num2;
			
			
			
		}
		
		
		System.out.println(result);
		
		driver.findElement(By.id("captcha")).sendKeys(Integer.toString(result));
		
		
		driver.findElement(By.xpath("//input[@type=\"submit\"]")).click();
		
		driver.switchTo().alert().accept();
		
		
	}

}
