package WebElementMethod.java;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReadText {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		Thread.sleep(1000);
		
		WebElement register = driver.findElement(By.cssSelector(".ico-register"));
		
		System.out.println(register.getText());
		
		WebElement poll =driver.findElement(By.cssSelector(".block.block-poll>div>strong"));
		
		System.out.println(poll.getText());
		
		
	}

}
