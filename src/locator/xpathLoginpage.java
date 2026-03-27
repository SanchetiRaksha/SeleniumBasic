package locator;

import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathLoginpage {
	
	static String email;
    static String password = "Raksha@123";

	
    public static void register(String email) throws InterruptedException {
  
    	
    		ChromeDriver driver = new ChromeDriver();
    		
    		driver.manage().window().maximize();
    		
    		driver.get("https://demowebshop.tricentis.com/");
    		Thread.sleep(3000);
    		
    		driver.findElement(By.xpath("/html/body/div[4]/div/div/div[2]/div/ul/li[1]/a")).click();
    		
    		driver.findElement(By.xpath("/html/body/div[4]/div/div[4]/div[2]/form/div/div[2]/div/div[2]/div/div[2]/label")).click();
    		Thread.sleep(1000);

    		driver.findElement(By.xpath("/html/body/div[4]/div/div[4]/div[2]/form/div/div[2]/div/div[2]/div[2]/input")).sendKeys("Raksha");
    		Thread.sleep(1000);

    		driver.findElement(By.xpath("/html/body/div[4]/div/div[4]/div[2]/form/div/div[2]/div/div[2]/div[3]/input")).sendKeys("Sancheti");
    		Thread.sleep(1000);

    		driver.findElement(By.xpath("/html/body/div[4]/div/div[4]/div[2]/form/div/div[2]/div/div[2]/div[4]/input")).sendKeys(email);
    		Thread.sleep(1000);
    		
    		driver.findElement(By.xpath("/html/body/div[4]/div/div[4]/div[2]/form/div/div[2]/div[3]/div[2]/div/input")).sendKeys("Raksha@123");	
    		Thread.sleep(1000);
  		
    		driver.findElement(By.xpath("/html/body/div[4]/div/div[4]/div[2]/form/div/div[2]/div[3]/div[2]/div[2]/input")).sendKeys("Raksha@123");
    		Thread.sleep(1000);
 		
    		driver.findElement(By.xpath("/html/body/div[4]/div/div[4]/div[2]/form/div/div[2]/div[4]/input")).click();
    		Thread.sleep(1000);
  		    		
    		driver.close();
    }
    
    public static void login(String email) throws InterruptedException {

        ChromeDriver driver = new ChromeDriver();
        
        driver.manage().window().maximize();
        
        driver.get("https://demowebshop.tricentis.com/");
        
        Thread.sleep(3000);
        
		driver.findElement(By.xpath("/html/body/div[4]/div/div/div[2]/div/ul/li[2]/a")).click();
		
		driver.findElement(By.xpath("/html/body/div[4]/div/div[4]/div[2]/div/div[2]/div/div[2]/div[2]/form/div[2]/input")).sendKeys(email);
		Thread.sleep(1000);

		
		driver.findElement(By.xpath("/html/body/div[4]/div/div[4]/div[2]/div/div[2]/div/div[2]/div[2]/form/div[3]/input")).sendKeys(password);
		Thread.sleep(1000);

		
		driver.findElement(By.xpath("/html/body/div[4]/div/div[4]/div[2]/div/div[2]/div/div[2]/div[2]/form/div[4]/input")).click();
		
		driver.findElement(By.xpath("/html/body/div[4]/div/div[4]/div[2]/div/div[2]/div/div[2]/div[2]/form/div[5]/input")).click();
		
		driver.close();	
       
    }
    		
}
