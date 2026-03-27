package MouseAndKeyboard;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RatingQspidersdemo {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demoapps.qspiders.com/");
			
		Thread.sleep(1000);
		
	    Actions act = new Actions(driver);
	    WebElement uitesting = driver.findElement(By.xpath("//a[@href='/ui']//main"));
	    act.moveToElement(uitesting).click().perform();
	    Thread.sleep(2000);
	    WebElement mousec = driver.findElement(By.xpath("//li[.//section[text()='Mouse Actions']]"));
	    act.moveToElement(mousec).click().perform();
	    Thread.sleep(2000);
	    WebElement mousehover = driver.findElement(By.xpath("//li//a//section[text()='Mouse Hover']"));
	    act.moveToElement(mousehover).click().perform();
	    Thread.sleep(2000);
	    WebElement ratingsec = driver.findElement(By.linkText("Ratings"));
	    act.moveToElement(ratingsec).click().perform();
	    Thread.sleep(2000);
	    List<WebElement> stars = driver.findElements(
	    	    By.cssSelector("svg.Rating.cursor-pointer")
	    	);

	    	for (WebElement star : stars) {
	    	    act.moveToElement(star).click().perform();
	    	}
	}

}


