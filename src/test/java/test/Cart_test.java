package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.Base;
import page.Cart;

public class Cart_test extends Base{
	@Test(priority=1)
	public void test()
	{
		test=report.createTest("Cart page");
        Cart ob= new Cart(d);
       String actitle= ob.Title();
       ob.values();
       if(actitle.contains(" Cart"))
       {
       	System.out.println(" Cart Title is present");

       }
       else
       {
          	System.out.println(" Cart Title is absent");

       }
       if(ob.but())
       {
           System.out.println("Proceed Button is enabled");

       }
       else
       {
           System.out.println("Proceed Button is not enabled");

       }
	}
       @Test(priority=2)
       public void test2()
       {
           Cart ob= new Cart(d);
            ob.cartvalues();
       }
      
	}


