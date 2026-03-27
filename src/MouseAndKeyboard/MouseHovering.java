package MouseAndKeyboard;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHovering {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.myntra.com/");
		Thread.sleep(1000);
	    Actions act = new Actions(driver);

	    WebElement genz =driver.findElement(By.xpath("//a[@data-group='genz']"));
	    act.moveToElement(genz).perform();
	    Thread.sleep(1000);
	    WebElement jeans = driver.findElement(By.xpath("//a[text()='Jeans Under ₹599' and @data-reactid='878']"));
	    act.click(jeans).perform();
	    	
		
	}

}
