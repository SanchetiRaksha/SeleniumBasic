import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class TestCase2 extends BasicMockTestCase2 {
	public static void main(String[] args) {

		precondition();
		login();

		Actions act = new Actions(driver);

		// Scroll down
		WebElement bottom = driver.findElement(By.linkText("Facebook"));
		act.scrollToElement(bottom).perform();

		// Find all social media links
		List<WebElement> links = driver.findElements(By.xpath("//div[@class='column follow-us']//a"));

		// Click each link
		for(WebElement ele : links) {
			ele.click();
		}

		// Click create new account in Facebook
		driver.findElement(By.xpath("//span[text()='Create new account']")).click();
		

		logout();
		postCondition();
	}
	

}
