package UitilityClass.java;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {
	
	public static ChromeDriver driver = null;                              //Used for global scope
public static void precondition() throws InterruptedException {
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	Thread.sleep(1000);
	driver.get("https://demowebshop.tricentis.com/");
	}
	
	public static void login() {
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("rakshasancheti03@gmail.com");
		driver.findElement(By.name("Password")).sendKeys("raksha0311");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
	}
	
	public static void logout() {
		driver.findElement(By.linkText("Log out")).click();		
	}
	
	public static void postCondition() {
		driver.close();
	}
}

