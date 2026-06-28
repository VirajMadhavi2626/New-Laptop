package New1;

import java.time.Duration;


import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class Demolatest {
	
	WebDriver driver;
	
	
	@BeforeMethod
	public void test() {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Viraj\\Downloads\\chromedriver-win64\\chromedriver.exe");
		driver= new ChromeDriver(); 
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		driver.get("https://demoqa.com/alerts");
		}
		
		@Test(enabled=false)
		public void firsttest() {
			
			WebElement name = driver.findElement(By.xpath("//*[@placeholder='First Name']"));
			
			name.sendKeys("Tedffgffgfrg787979st");
			
			System.out.println("Entered text: " + name.getAttribute("value"));
		
			driver.findElement(By.xpath("//*[@placeholder='First Name']")).clear();
			
			 //driver.navigate().to("https://google.com");
		
			System.out.println("Testing name : " + driver.getCurrentUrl());
					
		}
		@Test(priority=1)
		public void secondone() {
			
			WebElement test1 = driver.findElement(By.xpath("//*[@id='alertButton']"));
			
			boolean b1 = test1.isDisplayed();
			System.out.println(b1);
			test1.click();
			
			Alert alert = driver.switchTo().alert();
			System.out.println(alert.getText());
			alert.accept();
			Assert.assertTrue(b1);
		}
		@Test(dependsOnMethods = "secondone" )
		public void newonetest() {
			
			
			WebElement test = driver.findElement(By.xpath("//*[@id='timerAlertButton']"));	
			
			test.click();
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.alertIsPresent());
			
			Alert alert = driver.switchTo().alert();
			System.out.println(alert.getText());
			alert.accept();
			
		}
		
		@Test
		public void thirtest() {
			
			driver.findElement(By.xpath("//*[@id='confirmButton']")).click();
			Alert alert = driver.switchTo().alert();
			System.out.println(alert.getText());
			alert.accept();
			

			
			
	
}
		
		@AfterMethod
		
		public void close() {
			
			driver.close();
		}
		
		
}
