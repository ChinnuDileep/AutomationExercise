package test;

import org.testng.annotations.Test;

import Base.Base;
import page.Home;

public class Home_test extends Base {
	@Test(priority =1)
	public void test1()
	{
		test=report.createTest("Home page");
		Home ob=new Home(d);
		String ele=ob.pagesor();
		
		if(ele.contains("Category"))
		{
			System.out.println("Category title is present ");
		}
		else
		{
			System.out.println("Category title is not present");
		}
		ob.value();

	}
	@Test(priority=2)
	public void test2()
	{
		Home ob= new Home(d);
		String pag=ob.pagesor();
		if(pag.contains("Women - Dress Products"))
		{
			System.out.println("Women - Dress Products Title is present");
		}
		else
		{
			System.out.println("Women - Dress Products Title is absent");

		}
			
	}
	@Test(priority=3)
	public void test3()
	{
		Home ob= new Home(d);
        ob.selection();
		
	}
}
