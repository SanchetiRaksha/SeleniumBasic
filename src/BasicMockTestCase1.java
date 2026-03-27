import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BasicMockTestCase1 {
	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/login");
		String expectedUrl = "https://demowebshop.tricentis.com/login";
		String actualUrl = driver.getCurrentUrl();

		if(actualUrl.equals(expectedUrl)) {
		    System.out.println("Page is verified");
		} else {
		    System.out.println("Page is not verified");
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("rakshasancheti03@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("raksha0311");
		driver.findElement(By.xpath("//input[@class='button-1 login-button']")).click();
		Actions act = new Actions(driver);
		WebElement seleniumSymbol = driver.findElement(By.linkText("$25 Virtual Gift Card"));
		act.scrollToElement(seleniumSymbol).perform();		
		act.click(seleniumSymbol).perform();
		driver.findElement(By.name("giftcard_2.RecipientName")).sendKeys("Vanya Lalwani");
		driver.findElement(By.name("giftcard_2.RecipientEmail")).sendKeys("vanyalalwani12@gmai.com");
		driver.findElement(By.name("giftcard_2.Message")).sendKeys("Hey you received your gift");
		driver.findElement(By.id("addtocart_2_EnteredQuantity")).clear();
		driver.findElement(By.id("addtocart_2_EnteredQuantity")).sendKeys("2");
		driver.findElement(By.xpath("//input[@class='button-1 add-to-cart-button']")).click();
		driver.findElement(By.linkText("Log out")).click();
		driver.close();

		
		
	}
}
