package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
	@FindBy(name="email")
	WebElement email;
	@FindBy(name="password")
	WebElement pass;
	@FindBy(xpath="//*[@id=\"form\"]/div/div/div[1]/div/form/button")
	WebElement log;
	WebDriver d;
	public Login(WebDriver d) {
		this.d=d;
		PageFactory.initElements(d,this);
	}
	
	public void values(String Username,String Password)
	
	{
		email.clear();
		email.sendKeys(Username);
		pass.clear();
		pass.sendKeys(Password);
		log.click();
	}

}
