package page;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Checkout {
	@FindBy(xpath="//*[@id=\"cart_items\"]/div/div[7]/a")
	WebElement button1;
	@FindBy(xpath="//*[@id=\"ordermsg\"]/textarea")
	WebElement comment;
	
	@FindBy(name="name_on_card")
	WebElement cardname;
	@FindBy(name="card_number")
	WebElement cardnum;
	@FindBy(name="cvc")
	WebElement cvc;
	@FindBy(name="expiry_month")
	WebElement expmonth;
	@FindBy(name="expiry_year")
	WebElement expyear;
	@FindBy(id="submit")
	WebElement confirm;
	WebDriver d;
    public Checkout(WebDriver d) {
		this.d=d;
		PageFactory.initElements(d,this);
	}
    public String Title()
    {
    	return d.getPageSource();

}
    public boolean butto()
    {
    	return button1.isEnabled();
    }
    public void com(String comme) {
    	comment.sendKeys(comme);
    }
    public void values()
    {
    	button1.click();
    }
    public void card(String Cname,String Cnum,String Cv,String expirymonth,String year)
    {
    	cardname.sendKeys(Cname);;
    	cardnum.sendKeys(Cnum);;
    	cvc.sendKeys(Cv);
    	expmonth.sendKeys(expirymonth);
    	expyear.sendKeys(year);
    	confirm.click();
    	String ur=d.getCurrentUrl();
    	System.out.println(ur);
    	}
    public  String order()
    {
    	
    	return d.getPageSource();
    }
    
}