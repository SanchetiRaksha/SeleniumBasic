package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class giftCardsrelativepath {
	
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
		
			driver.findElement(By.xpath("//a[contains(text(),'Gift Cards')]")).click();
			Thread.sleep(2000);

    		driver.findElement(By.xpath("//a[contains(text(),'$25 Virtual Gift Card')]")).click(); 
			Thread.sleep(2000);

      		driver.findElement(By.xpath("//input[@id='giftcard_2_RecipientName']")).sendKeys("Sarvi");
			Thread.sleep(2000);

      		driver.findElement(By.xpath("//input[@id='giftcard_2_RecipientEmail']")).sendKeys("sarvi.12@gmail.com");
			Thread.sleep(2000);
    		
      		driver.findElement(By.xpath("//textarea[@id='giftcard_2_Message']")).sendKeys("Send to you gift card");
			Thread.sleep(2000);
		
			driver.findElement(By.xpath("//input[@id='addtocart_2_EnteredQuantity']")).clear();
			Thread.sleep(2000);

			driver.findElement(By.xpath("//input[@id='addtocart_2_EnteredQuantity']")).sendKeys("2");
			Thread.sleep(2000);

      		driver.findElement(By.xpath("//input[@id='add-to-cart-button-2']")).click();
			Thread.sleep(2000);
   		
            driver.findElement(By.xpath("//a[text()='Shopping cart']")).click();
            Thread.sleep(2000);
 		
      		driver.findElement(By.xpath("//input[@name='removefromcart']")).click();
			Thread.sleep(2000);
		
		    driver.findElement(By.xpath("//input[@name=\"updatecart\"]")).click();
			Thread.sleep(2000);
		
			driver.findElement(By.xpath("//a[text()='Log out']")).click();
			Thread.sleep(2000);
			
			driver.close();
					

}
}
