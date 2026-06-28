package New1;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Fristproject {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        // Correct ChromeDriver path
        System.setProperty("webdriver.chrome.driver", "C:\\drivers\\chromedriver.exe");
        driver = new ChromeDriver();

        driver.manage().deleteAllCookies();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        driver.get("https://www.google.com");
    }

    @Test
    public void testwr() throws InterruptedException {
        // Login
        driver.findElement(By.xpath("//*[@placeholder='Username' and @id='email']")).sendKeys("virajsuperadmin");
        driver.findElement(By.xpath("//*[@id='password'][1]")).sendKeys("Viraj@262626");  
        driver.findElement(By.xpath("//*[@id='btnLogin'][1]")).click();

        // Wait for and close popup
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@class='btn-icon fas fa-times']"))).click();

        // Hover over Setup menu
        WebElement setup = driver.findElement(By.xpath("//*[text()='Setup']"));
        Actions action = new Actions(driver);
        action.moveToElement(setup).perform();

        System.out.println("Setup hovered successfully!");
    }
}
