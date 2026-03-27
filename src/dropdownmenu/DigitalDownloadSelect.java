package dropdownmenu;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DigitalDownloadSelect {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
		
		WebElement sortBy = driver.findElement(By.xpath("//select[@id='products-orderby']"));
		Select sel = new Select(sortBy);
		
		int i=0;
		List<WebElement> op = sel.getOptions();
		
		for (WebElement web : op) {
			sortBy = driver.findElement(By.xpath("//select[@id='products-orderby']"));
		     sel = new Select(sortBy);
			sel.selectByIndex(i++);
			Thread.sleep(1000);
		}
	}
}