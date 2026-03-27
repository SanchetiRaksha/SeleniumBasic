package locator;

import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment2 {

	public static void main(String[] args) {
		
		Random r = new Random();
		int num = r.nextInt(1000);
		System.out.println(num);
		
		String email = "raksha"+num+"@gmail.com";
		System.out.println(email);
		
		
	ChromeDriver driver = new ChromeDriver();
	
	driver.manage().window().maximize();
	
	driver.get("https://demowebshop.tricentis.com/");
	
	WebElement register = driver.findElement(By.className("ico-register"));
	
	register.click();
	
	driver.findElement(By.id("gender-female")).click();
	
	driver.findElement(By.name("FirstName")).sendKeys("Raksha");
	
	driver.findElement(By.name("LastName")).sendKeys("Sancheti");
	
	driver.findElement(By.name("Email")).sendKeys(email);
	
	driver.findElement(By.name("Password")).sendKeys("raksha0311");
	
	driver.findElement(By.name("ConfirmPassword")).sendKeys("raksha0311");
	
	



	
	

	
	
	
	

	
	
	
	


	
	

	
	
	
	

	
	}
}
