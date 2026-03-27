package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class computer_relativexpath {
	
	public static void main(String[] args) throws InterruptedException {
		
	     ChromeDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.get("https://demowebshop.tricentis.com/");
			
			driver.findElement(By.xpath("//a[text()='Log in']")).click();
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//input[@id='Email']")).sendKeys("rakshasancheti03@gmail.com");
			Thread.sleep(2000);

			driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("raksha0311");
			Thread.sleep(2000);

			driver.findElement(By.xpath("//input[@id='RememberMe']")).click();
			Thread.sleep(2000);

			driver.findElement(By.xpath("//input[@value='Log in']")).click();
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//a[contains(text(),'Computers')]")).click();
			Thread.sleep(1000);
			
			driver.findElement(By.xpath("(//a[@title=\"Show products in category Desktops\"])[1]")).click();
			Thread.sleep(1000);
		
			driver.findElement(By.xpath("//a[contains(text(),'Build your own cheap computer')]")).click();
			Thread.sleep(1000);
		
			driver.findElement(By.xpath("(//input[@name='product_attribute_72_5_18'])[3]")).click();
			Thread.sleep(1000);
			
			driver.findElement(By.xpath("(//input[@name='product_attribute_72_6_19'])[1]")).click();
			Thread.sleep(1000);
			
			driver.findElement(By.xpath("(//input[@name='product_attribute_72_3_20'])[2]")).click();
			Thread.sleep(1000);
		
			driver.findElement(By.xpath("(//input[@name='product_attribute_72_8_30'])[1]")).click();
			Thread.sleep(1000);
		
			driver.findElement(By.xpath("(//input[@name='product_attribute_72_8_30'])[2]")).click();
			Thread.sleep(1000);
		
			driver.findElement(By.xpath("(//input[@name='product_attribute_72_8_30'])[3]")).click();
			Thread.sleep(1000);
		
			driver.findElement(By.xpath("//input[@id='add-to-cart-button-72']")).click();
			Thread.sleep(1000);
			
		    driver.findElement(By.xpath("(//input[@value='Add to cart'])[3]")).click();
			Thread.sleep(1000);
	    
		    driver.findElement(By.xpath("(//span[@class='cart-label'])[1]")).click();
			Thread.sleep(1000);

			driver.findElement(By.xpath("//input[@name='removefromcart']")).click();
			Thread.sleep(1000);
		
		    driver.findElement(By.xpath("//input[@name=\"updatecart\"]")).click();
			Thread.sleep(1000);
			
			driver.findElement(By.xpath("//a[text()='Log out']")).click();


			driver.close();


			
			






			
			


}
}