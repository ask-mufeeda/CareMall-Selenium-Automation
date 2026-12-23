package Page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Searchpage {
WebDriver driver;
public Searchpage(WebDriver driver) {
	this.driver=driver;
}
By Search=By.xpath("//input[@placeholder='Search for products, categories...']");
By optn = By.xpath("//p[text()='Buarn PowerChop 2L Electric Chopper – 400W | 4-Layer Twin Blade']");
public void searchbtn(String string) {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    WebElement searchbox = wait.until(ExpectedConditions.elementToBeClickable(Search));

    searchbox.click();
    searchbox.sendKeys(Keys.CONTROL, "a");
    searchbox.sendKeys(string);}
	public void optnbtn() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    WebElement productOption = wait.until(ExpectedConditions.elementToBeClickable(optn));
	    productOption.click();
	}


	public void prodctselect() {

	    By selectoptn = By.xpath("//div[@class='flex gap-2 items-center min-w-0']");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

	    wait.until(ExpectedConditions.elementToBeClickable(selectoptn)).click();
	}
	
	public void addtowishlist() {

		By addtowishlist = By.xpath("//button[.//span[normalize-space()='Save To Wishlist']]");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    WebElement wishlist = wait.until(
	        ExpectedConditions.elementToBeClickable(addtowishlist)
	    );

	    wishlist.click();
	  
	}
	public void addtocart() {
		By addtocart = By.xpath("//button[contains(text(),'Add to Cart')]");		
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    WebElement cart = wait.until(
	        ExpectedConditions.elementToBeClickable(addtocart)
	    );
	    cart.click();
	}
	public void viewcart() throws InterruptedException {
		By showcart =By.xpath("//div[@class='w-full bg-red-500 md:bg-white border-b relative']//button[3]//*[name()='svg']");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    WebElement viewcart = wait.until(
	        ExpectedConditions.elementToBeClickable(showcart)
	    );
	    viewcart.click();
		
	}
	public void clickviewt() {
	    By vclick = By.xpath("//button[normalize-space()='View Cart']");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    WebElement clickviewt= wait.until(
	        ExpectedConditions.elementToBeClickable(vclick)
	    );
	    clickviewt.click();
	}
	public void placeorder() {
		By placeorder = By.xpath("//button[normalize-space()='Place Order']");
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		    WebElement order = wait.until(
		        ExpectedConditions.elementToBeClickable(placeorder)
		    );

		    order.click();
	}
	
	public void selectadress() {
		By address = By.xpath("//input[@type='radio' and @name='address']");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    WebElement radio = wait.until(
	        ExpectedConditions.elementToBeClickable(address)
	    );

	    radio.click();
	}
	public void confmadrs() {

	    By confirm = By.xpath("//button[normalize-space()='Confirm Address']");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    WebElement conf = wait.until(
	        ExpectedConditions.elementToBeClickable(confirm)
	    );

	    conf.click();
	}
	}

