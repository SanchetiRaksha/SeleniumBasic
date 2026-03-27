package Popup;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MultiplePopQtalkAssign4 {

    public static void main(String[] args) throws InterruptedException, IOException {
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("file:///C:/Users/HP/Downloads/MultipleWindow.html");
        Thread.sleep(2000);

        driver.findElement(By.xpath("//input[@value='Open Food Sites']")).click();
        Thread.sleep(3000);

        String parentId = driver.getWindowHandle();

        Set<String> allWindows = driver.getWindowHandles();

        for (String id : allWindows) {

            if (!id.equals(parentId)) {

                driver.switchTo().window(id);

                String title = driver.getTitle();

                if (title.contains("Olive")) {

                    driver.manage().window().maximize();

                    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

                    wait.until(ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[text()='Accept']")
                    )).click();

                    wait.until(ExpectedConditions.elementToBeClickable(
                            By.xpath("//li[@id='header-login-link']//a")
                    )).click();

                    TakesScreenshot ts = (TakesScreenshot) driver;
                    File src = ts.getScreenshotAs(OutputType.FILE);
                    File dest = new File("C:\\SeleniumFile\\olive.png");
                    FileHandler.copy(src, dest);

                    System.out.println("Screenshot taken successfully");
                }
            }
        }

        driver.quit();
    }
}
