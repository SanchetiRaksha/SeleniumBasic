package MouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class QspidesDragPositions {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dragDrop/dragToCorrect?sublist=2");
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		WebElement ele1 = driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
		WebElement ele2 = driver.findElement(By.xpath("//div[text()='Laptop Charger']"));
		WebElement ele3 = driver.findElement(By.xpath("//div[text()='Mobile Cover']"));
		WebElement ele4 = driver.findElement(By.xpath("//div[text()='Laptop Cover']"));
		Thread.sleep(2000);
		WebElement mobileAccesories = driver.findElement(By.xpath("//div[text()='Mobile Accessories']"));
		WebElement laptopAccesories = driver.findElement(By.xpath("//div[text()='Laptop Accessories']"));
		Thread.sleep(1000);
		act.dragAndDrop(ele1, mobileAccesories).perform();
		Thread.sleep(1000);
		act.dragAndDrop(ele2, laptopAccesories).perform();
		act.dragAndDrop(ele3, mobileAccesories).perform();
		Thread.sleep(1000);
		act.dragAndDrop(ele4, laptopAccesories).perform();
			

	}

}
