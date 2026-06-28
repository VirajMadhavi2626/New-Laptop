package New1;

import java.io.File;


import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.google.common.io.Files;

public class Demo {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Viraj\\Downloads\\chromedriver-win64\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/automation-practice-form");
    }

    @Test
    public void uploadFileTest() throws IOException {
        // Upload file - full path to the file
        driver.findElement(By.id("uploadPicture")).sendKeys("C:\\Users\\Viraj\\Downloads");

        System.out.println("File uploaded successfully!");
        
        File screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        
       Files.copy(screenshot, new File("C:\\Users\\Viraj\\Downloads\\Java chromedriver\\new100.jpg"));
       
       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10, 0));
       WebElement newmt = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("cc")));
       
       newmt.click();
    }

    
    }

