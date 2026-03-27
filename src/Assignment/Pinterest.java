package Assignment;

import org.openqa.selenium.chrome.ChromeDriver;

public class Pinterest {
	
	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://in.pinterest.com/");
		
		driver.close();
		}

}
