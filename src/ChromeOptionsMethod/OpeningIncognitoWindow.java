package ChromeOptionsMethod;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class OpeningIncognitoWindow {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeOptions options = new ChromeOptions();                                 //Create ChromeOptions
		
		options.addArguments("--incognito");
		
		ChromeDriver driver = new ChromeDriver(options);                              // add arguments
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		Thread.sleep(2000);
		
		System.out.println("I am in DWS");
		
		driver.findElement(By.className("ico-login")).click();
		
		driver.findElement(By.id("Email")).sendKeys("rakshasancheti03@gmail.com");
		
		driver.findElement(By.id("Password")).sendKeys("raksha0311");
		
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		
	System.out.println("Login is Successful");
	}

}
