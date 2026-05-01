package page;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Home {
	@FindBy(xpath="//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[2]/a")
	WebElement product;
	@FindBy(xpath="//*[@id=\"accordian\"]/div[1]/div[1]/h4/a")
	WebElement women;
	@FindBy(xpath="//*[@id=\"Women\"]/div/ul/li[1]/a")
	WebElement dress;
	@FindBy(xpath="/html/body/section/div/div[2]/div[2]/div/div[3]/div/div[2]/ul/li/a")
	WebElement dress1;
	@FindBy(xpath="/html/body/section/div/div/div[2]/div[2]/div[2]/div/span/button")
	WebElement cart1;
	@FindBy(xpath="//*[@id=\"cartModal\"]/div/div/div[3]/button")
	WebElement button1;
	@FindBy(xpath="	//*[@id=\"accordian\"]/div[2]/div[1]/h4/a")
	WebElement dress2;
	@FindBy(xpath="	//*[@id=\"Men\"]/div/ul/li[1]/a")
	WebElement shirt;
	@FindBy(xpath="	/html/body/section/div/div[2]/div[2]/div/div[3]/div/div[2]/ul/li/a")
	WebElement shirt1;
	@FindBy(xpath="	/html/body/section/div/div/div[2]/div[2]/div[2]/div/span/button")
	WebElement cart2;
	@FindBy(xpath="		//*[@id=\"cartModal\"]/div/div/div[3]/button")
	WebElement button2;
	WebDriver d;
      public Home(WebDriver d) {
		this.d=d;
		PageFactory.initElements(d,this);
	}
      public void value()
      {
    	  d.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

    	  product.click();
    	  JavascriptExecutor js = (JavascriptExecutor) d;
    	  js.executeScript("window.scrollBy(0, 1000)");
    	  women.click();
    	  dress.click();
      }
      public void selection()
      {
    	  d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    	  dress1.click();
    	  cart1.click();
    	  button1.click();
    	  dress2.click();
    	  shirt.click();
    	  shirt1.click();
    	  cart2.click();
    	  button2.click();
    	  
      }
      public String pagesor()
      {
    	  return d.getPageSource();
      }
	

}
