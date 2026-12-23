package Base;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Homepage extends Baseclass {
	 @Test
	    public void verifyTitle() {

	        String title = driver.getTitle();

	        System.out.println("CareMall Page Title: " + title);
	        Assert.assertTrue(title.length()>0,"page title should not empty");

}
}