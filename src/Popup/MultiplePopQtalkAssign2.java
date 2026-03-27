package Popup;

import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class MultiplePopQtalkAssign2 {

    public static void main(String[] args) throws Exception {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        ChromeDriver driver = new ChromeDriver(options);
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
                String title = driver.getTitle();
                if (title.contains("Barbeque")) {
                    driver.manage().window().maximize();
                    System.out.println("Barbeque page opened");
                } else {
                    driver.close();
                }
            }
        }
    }
}
