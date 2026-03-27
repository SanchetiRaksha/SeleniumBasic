package Popup;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultiplePopQtalkAssign3 {
	public static void main(String[] args)  throws InterruptedException {
		        ChromeDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();
		        driver.get("file:///C:/Users/HP/Downloads/MultipleWindow.html");
		        Thread.sleep(2000);		       
		        driver.findElement(By.xpath("//input[@value='Open Food Sites']")).click();
		        Thread.sleep(2000);
		        String parentId = driver.getWindowHandle();
		        Set<String> allWindows = driver.getWindowHandles();
		        for (String id : allWindows) {
		            if (!id.equals(parentId)) {
		                driver.switchTo().window(id);
		                driver.manage().window().maximize();
		                System.out.println("Child window maximized");
		            }
		        }
		        driver.switchTo().window(parentId);
		        driver.manage().window().minimize();
		        System.out.println("Parent window minimized");
		        Thread.sleep(2000);
		        driver.close();
		    }
		}

	


