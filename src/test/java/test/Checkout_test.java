package test;

import org.testng.annotations.Test;

import Base.Base;
import page.Cart;
import page.Checkout;

public class Checkout_test extends Base{
	@Test(priority=1)
	public void test()
	{
		test=report.createTest("Checkout page");
        Checkout ob= new Checkout(d);
        String tit=ob.Title();
        if(tit.contains("Review Your Order"))
        {
        	System.out.println("Review Your Order is present");
        }
        else
        {
        	System.out.println("Review Your Order is absent");

        }
        ob.com("Pack well");

}
	@Test(priority=2)
	public void test2()
	{
        Checkout ob= new Checkout(d);

		if(ob.butto())
		{
        	System.out.println("Place order Button is enabled");

		}
		else
		{
        	System.out.println("Place order Button is not enabled");

		}
		ob.values();
	}
	@Test(priority=3)
	public void test3()
	{
        Checkout ob= new Checkout(d);
        ob.card("Chinnu", "G123456", "345", "05", "2028");
	}
	@Test(priority=4)
	public void test4()
	{
        Checkout ob= new Checkout(d);
       String tilt= ob.order();
       if(tilt.contains("Order Placed!"))
       {
    	   System.out.println("Order Placed! successfully");
       }
       else
       {
    	   System.out.println("Order not Placed ");
       }
	}
}
