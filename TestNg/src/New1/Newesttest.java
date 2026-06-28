package New1;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Newesttest {
	
	WebDriver driver;
		
	@BeforeMethod
    public void setup() {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Viraj\\Downloads\\chromedriver-win64\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/automation-practice-form");
			
	}
	
	@Test
	public void newtest() throws InterruptedException {
		
		driver.findElement(By.xpath("//*[@id='dateOfBirthInput']")).clear();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id='dateOfBirthInput']")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@class='react-datepicker__day react-datepicker__day--004 react-datepicker__day--selected react-datepicker__day--weekend']")).click();
		}

}
