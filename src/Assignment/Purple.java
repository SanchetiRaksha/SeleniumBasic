package Assignment;

import org.openqa.selenium.chrome.ChromeDriver;

public class Purple {
	
	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.purplle.com/?srsltid=AfmBOopWN2-NPT-bGBckWMiejWyjvaBd7m2aMhdXYz4EIziOwH3GOKzp");
		
		driver.close();
	}

}
