package Popup;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultiplePopupQtalk {
    public static void main(String[] args) throws InterruptedException {
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("file:///C:/Users/HP/Downloads/MultipleWindow.html");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@value='Open Food Sites']")).click();
        Thread.sleep(2000);
        String parentHandle = driver.getWindowHandle();
        Set<String> allHandles = driver.getWindowHandles();
        for (String handle : allHandles) {
        if (!handle.equals(parentHandle)) { 
                driver.switchTo().window(handle);
                String url = driver.getCurrentUrl();
                System.out.println("Child URL: " + url);
                Thread.sleep(2000);
                driver.close();
            }
        }        
        driver.switchTo().window(parentHandle);
        driver.quit();
     
    }
}

