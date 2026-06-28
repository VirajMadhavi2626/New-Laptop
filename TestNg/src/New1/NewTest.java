package New1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class NewTest {
	
	WebDriver driver;
	
	@BeforeMethod
	
	public void test() {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Viraj\\Downloads\\chromedriver-win64\\chromedriver.exe");
        driver = new ChromeDriver();

        driver.manage().deleteAllCookies();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        driver.get("https://demoqa.com/select-menu");
	}
  @Test
  public void f() {
	  
	  driver.findElement(By.xpath("(//*[@class='css-19bb58m'])[1]")).click();
	  driver.findElement(By.xpath("//*[text()='Another root option']")).click();
	 //Select select = new Select(driver.findElement(By.xpath("(//*[@class='css-19bb58m'])[1]")));
	 // select.selectByVisibleText("Group 1, option 1");
	  String a1 = driver.findElement(By.xpath("//*[text()='Another root option']")).getText();
	  String b1 = "Another root option1";
	  
	  Assert.assertEquals(a1, b1);
	  
	  
	  
  }
}
