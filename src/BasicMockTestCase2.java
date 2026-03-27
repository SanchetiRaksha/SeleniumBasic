//import java.time.Duration;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.interactions.Actions;
//
//public class BasicMockTestCase2 {
//	
//	public static ChromeDriver driver = null;                              //Used for global scope
//public static void precondition() throws InterruptedException {
//	driver = new ChromeDriver();
//	driver.manage().window().maximize();
//	String expectedUrl = "https://demowebshop.tricentis.com/login";
//	String actualUrl = driver.getCurrentUrl();
//
//	if(actualUrl.equals(expectedUrl)) {
//	    System.out.println("Page is verified");
//	} else {
//	    System.out.println("Page is not verified");
//	}
//	driver.get("https://demowebshop.tricentis.com/");
//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//	}
//
//
//	
//	public static void login() {
//		driver.findElement(By.className("ico-login")).click();
//		driver.findElement(By.id("Email")).sendKeys("rakshasancheti03@gmail.com");
//		driver.findElement(By.name("Password")).sendKeys("raksha0311");
//		driver.findElement(By.cssSelector(".button-1.login-button")).click();
//		Actions act = new Actions(driver);
//		WebElement seleniumSymbol = driver.findElement(By.linkText("Facebook"));
//		act.scrollToElement(seleniumSymbol).perform();
//		driver.findElement(By.linkText("Facebook")).click();
//		driver.findElement(By.linkText("Twitter")).click();
//		driver.findElement(By.linkText("RSS")).click();
//		driver.findElement(By.linkText("YouTube")).click();
//		driver.findElement(By.linkText("Google+")).click();
//		driver.findElement(By.xpath("//span[text()='Create new account']")).click();
//		driver.findElement(By.xpath("//input[contains(@id,'_R_mahcijikacppb6amH1_')")).sendKeys("Raksha");
//	}
//	
//	public static void logout() {
//		driver.findElement(By.linkText("Log out")).click();		
//	}
//	
//	public static void postCondition() {
//		driver.close();
//		
//	}
//
//}




















import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicMockTestCase2 {

	public static ChromeDriver driver = null;

	public static void precondition() {

		driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://demowebshop.tricentis.com/login");

		String expectedUrl = "https://demowebshop.tricentis.com/login";
		String actualUrl = driver.getCurrentUrl();

		if (actualUrl.equals(expectedUrl)) {
			System.out.println("Page is verified");
		} else {
			System.out.println("Page is not verified");
		}

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}

	public static void login() {

		driver.findElement(By.id("Email")).sendKeys("rakshasancheti03@gmail.com");
		driver.findElement(By.name("Password")).sendKeys("raksha0311");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
	}

	public static void logout() {

		driver.findElement(By.linkText("Log out")).click();
	}

	public static void postCondition() {

		driver.quit();
	}
}
