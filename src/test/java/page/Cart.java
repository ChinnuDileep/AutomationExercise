package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cart {
	@FindBy(xpath="//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[3]/a")
	WebElement cartlink;
	@FindBy(xpath="//*[@id=\"product-28\"]/td[6]/a/i")
	WebElement remove;
	@FindBy(xpath="//*[@id=\"do_action\"]/div[1]/div/div/a")
	WebElement button1;
	
	WebDriver d;
    public Cart(WebDriver d) {
		this.d=d;
		PageFactory.initElements(d,this);
	}
    public String Title()
    {
    	return d.getPageSource();
    }
    public boolean but()
    {
    	return button1.isEnabled();
    }
    public void values()
    {
        cartlink.click();

    }
    public void cartvalues()
    {
      remove.click();
      button1.click();
       
    }

}
