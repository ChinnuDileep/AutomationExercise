package test;

import org.testng.annotations.Test;

import Base.Base;
import page.Login;
import util.Utilexcel;


public class Login_test extends Base{
	@Test()
	public void test1()
	{
		test=report.createTest("Login page");

		Login ob= new Login(d);
		String xl="C:\\Users\\hp\\Desktop\\project.xlsx";
		String sheet="project";
		int rowcount=Utilexcel.getRowCount(xl, sheet);
		for(int i=1;i<=rowcount;i++)
		{
			
			String Username=Utilexcel.getCellValues(xl, sheet, i, 0);
			System.out.println("username:"+Username);
			String Password=Utilexcel.getCellValues(xl, sheet, i, 1);
			System.out.println("password:"+Password);
			ob.values(Username, Password);
			String acurl=d.getCurrentUrl();
			String exturl="https://automationexercise.com/";
			if(acurl.equals(exturl))
			{
				System.out.println("Test pass");
			}
			else
			{
				System.out.println("Test fail");
			}
			}

	}

}
