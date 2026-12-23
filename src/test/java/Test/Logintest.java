package Test;

import java.util.Scanner;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.Baseclass;
import Page.Loginpage;

public class Logintest extends Baseclass {
@Test
public void verifyloginpage() throws InterruptedException {
	Loginpage lp=new Loginpage(driver);
	lp.acntbtn();
	lp.loginbtn();
	lp.phnnum("9544486638");
	lp.otpbtn();
	lp.waitAndVerifyOTP();
	// Wait while you complete OTP verification manually
    
        Thread.sleep(6000);
        Assert.assertTrue(driver.getTitle().contains("Home") == false,
                "Login failed");

        System.out.println("Login successful!");
}
}

