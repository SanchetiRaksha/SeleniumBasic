package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickOnRegister {
public static void main(String[] args) throws InterruptedException {
		
		//Open the browser
		ChromeDriver driver = new ChromeDriver();
		
		//maximize the browser
		driver.manage().window().maximize();
		
		//enter into webpage
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		WebElement register = driver.findElement(By.className("ico-register"));
		register.click();
		Thread.sleep(3000);
		driver.close();
		

}
}
