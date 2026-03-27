package locator;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class digitalDownload_Assiginment {

	public static void main(String[] args) throws InterruptedException{
				
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
	
		driver.findElement(By.xpath("//a[text()='Log in']")).click();
		
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//input[@id='Email']")).sendKeys("rakshasancheti03@gmail.com");
		Thread.sleep(1000);
	
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("raksha0311");
		Thread.sleep(1000);
	
		driver.findElement(By.xpath("//input[@id='RememberMe']")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		Thread.sleep(1000);
	
		driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("(//input[@value='Add to cart'])[1]")).click();
		Thread.sleep(1000);
	
		driver.findElement(By.xpath("(//input[@value='Add to cart'])[2]")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("(//input[@value='Add to cart'])[3]")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//a[text()='Shopping cart']")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("(//input[@name='removefromcart'])[1]")).click();
		Thread.sleep(1000);
	
		driver.findElement(By.xpath("(//input[@name='removefromcart'])[2]")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("(//input[@name='removefromcart'])[3]")).click();
		Thread.sleep(1000);
			
		driver.findElement(By.xpath("//input[@name='updatecart']")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//a[text()='Log out']")).click();
		Thread.sleep(1000);

		
		driver.close();
				
	} }