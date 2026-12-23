package Base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Baseclass {
public static WebDriver driver;
@BeforeTest
public void setup() {

    if (driver == null) {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://caremallonline.com/");
    }
}
@Test
public void verifytitle() {
	String title=driver.getTitle();
	Assert.assertTrue(title.length()>0,  "Page title should not be empty");
}
@AfterTest
public void teardown() {
	//if(driver!=null) {
		//driver.quit();
	}
}

