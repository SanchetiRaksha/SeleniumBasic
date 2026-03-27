package WebDrivermethods;

import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyByTitle {
	
	public static void main(String[] args) throws InterruptedException {
		
String expected_title = "Demo Web Shop";
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		Thread.sleep(1000);
		
		String actual_title = driver.getTitle();
	
		if(expected_title.equals(actual_title)){
			
			System.out.println("i am in dws homepage and TestCase is pass");		
		}
		
		else {
			System.out.println("i am not in dws homepage and testCase is fail");
		}

		Thread.sleep(2000);
		driver.close();
	}

}
