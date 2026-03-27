package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IndependentAndDependent {
	
	public static void main(String[] args)  {
		
	     ChromeDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.get("https://demowebshop.tricentis.com/digital-downloads");
			
			WebElement album3rd = driver.findElement(By.xpath("//a[text()='3rd Album']/../following-sibling::div[3]/div/span"));
			System.out.println(album3rd.getText());
			
			WebElement music2 = driver.findElement(By.xpath("//a[text()='Music 2']/../following-sibling::div[3]/div/span"));
			System.out.println(music2.getText());
			
			WebElement music22 = driver.findElement(By.xpath("(//a[text()='Music 2'])[2]/../following-sibling::div[3]/div/span"));
			System.out.println(music22.getText());
			
			driver.close();

}
}
