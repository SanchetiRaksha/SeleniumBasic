package dropdownmenu;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Deselect {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/HP/Downloads/demo.html");
		Thread.sleep(3000);
		
		WebElement multi = driver.findElement(By.id("multiple_cars"));
		Select sel = new Select(multi);
		
		sel.selectByIndex(7);
		Thread.sleep(2000);
		sel.selectByValue("lr");
		Thread.sleep(2000);
		sel.selectByVisibleText("Jaguar");
		Thread.sleep(2000);
		
//		sel.deselectByIndex(7);
//		Thread.sleep(2000);
//		sel.deselectByValue("lr");
//		Thread.sleep(2000);
//		sel.deselectByVisibleText("Jaguar");
		
		sel.deselectAll();
		
		driver.close();
	}
}