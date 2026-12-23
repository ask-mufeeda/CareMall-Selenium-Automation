package Page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Base.Baseclass;

public class Loginpage extends Baseclass {
WebDriver driver;
public Loginpage(WebDriver driver){
	this.driver=driver;
}

By acnt=By.xpath("//button[@class='p-2 sm:p-3 hover:bg-gray-50 transition-colors duration-200 rounded-md outline-none']");

By login=By.xpath("//a[normalize-space()='Login']");
By num=By.xpath("//input[@name=\"phone\"]");
By otp=By.xpath("//button[normalize-space()='Send OTP']");
By verifyotp=By.xpath("//button[normalize-space()='Verify OTP']");

public void acntbtn() {
	driver.findElement(acnt).click();
}
public void loginbtn() {
	driver.findElement(login).click();
}
public void phnnum(String number) {
	driver.findElement(num).sendKeys(number);
}
public void otpbtn() {
	driver.findElement(otp).click();
}


public void waitAndVerifyOTP() {

 
    driver.findElement(verifyotp).click();
}













}
