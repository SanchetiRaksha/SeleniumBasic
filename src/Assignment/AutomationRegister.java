package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutomationRegister {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Register.html");
		Thread.sleep(2000);
		driver.navigate().refresh();
		
		driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("Dipika");
		driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("Mahajan");
		driver.findElement(By.xpath("//textarea[@ng-model='Adress']")).sendKeys("Jalgaon");
		driver.findElement(By.xpath("//input[@ng-model='Phone']")).sendKeys("9087654321");
		driver.findElement(By.xpath("//input[@ng-model='EmailAdress']")).sendKeys("Jalgaon@gmail.com");
		driver.findElement(By.xpath("//input[@value='FeMale']")).click();
		driver.findElement(By.xpath("//input[@value='Cricket']")).click();
		
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@id='msdd']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[text()='English']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//label[text()='Hobbies']")).click();
		Thread.sleep(1000);
     	driver.findElement(By.xpath("//select[@ng-model='Skill']")).click();
		Thread.sleep(1000);
     	driver.findElement(By.xpath("//option[text()='Certifications']")).click();
     	driver.findElement(By.xpath("//label[text()='Hobbies']")).click();

     	driver.findElement(By.xpath("//span[@class='selection']")).click();
    	driver.findElement(By.xpath("//li[text()='India']")).click();
    	Thread.sleep(1000);
    	driver.findElement(By.id("yearbox")).click();
    	Thread.sleep(1000);
    	driver.findElement(By.id("yearbox")).sendKeys("2000");
    	Thread.sleep(1000);
    	driver.findElement(By.xpath("//select[@ng-model='monthbox']")).click();
    	Thread.sleep(1000);
    	driver.findElement(By.xpath("//select[@ng-model='monthbox']")).sendKeys("May");
    	Thread.sleep(1000);
    	driver.findElement(By.xpath("//select[@ng-model='daybox']")).click();
    	Thread.sleep(1000);
    	driver.findElement(By.xpath("//select[@ng-model='daybox']")).sendKeys("5");
    	Thread.sleep(1000);
     	driver.findElement(By.xpath("//label[text()='Hobbies']")).click();
     	Thread.sleep(1000);
    	driver.findElement(By.id("firstpassword")).sendKeys("123456");
    	Thread.sleep(1000);
		driver.findElement(By.id("secondpassword")).sendKeys("123456");
		Thread.sleep(1000);
		driver.findElement(By.id("submitbtn")).click();
		Thread.sleep(2000);
		driver.close();
		
		
		
	}

}
