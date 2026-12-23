package Test;


import org.testng.annotations.Test;

import Base.Baseclass;
import Page.Searchpage;

public class productsearchtest extends Baseclass {

	@Test
	public void verifyproductsearch() throws InterruptedException {

	    Searchpage sp = new Searchpage(driver);

	    sp.searchbtn("Buarn PowerChop 2L Electric Chopper – 400W | 4-Layer Twin Blade");

	    sp.optnbtn();

	    sp.addtowishlist();
	    sp.addtocart();
	    sp.viewcart();
	    sp.clickviewt();
	    sp.placeorder();
	    sp.selectadress();
	    sp.confmadrs();
	}

}

