package MouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class QspidersDragAssignment {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dragDrop?sublist=0");
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		WebElement drag = driver.findElement(By.xpath("//div[text()='Drag Me']"));
		Thread.sleep(2000);
		act.dragAndDropBy(drag, -200, -150).perform();

	}

}
