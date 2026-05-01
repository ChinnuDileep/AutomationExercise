package util;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Utilexcel {

	
		public static String getCellValues(String xl,String sheet,int r,int c)
		{
			try {
				FileInputStream f=new FileInputStream(xl);
				XSSFWorkbook wb=new XSSFWorkbook(f);
				XSSFCell cell=wb.getSheet(sheet).getRow(r).getCell(c);
				if(cell.getCellType()==CellType.STRING)
				{
					return cell.getStringCellValue();
				}
				else {
					return cell.getRawValue();
				}
			}catch(Exception e)
			{
				return "";
			}
		}
		public static int getRowCount(String xl,String sheet)
		{
			try {
		
			FileInputStream f=new FileInputStream(xl);
			XSSFWorkbook wb=new XSSFWorkbook(f);
			return wb.getSheet(sheet).getLastRowNum();
			}
			catch(Exception e)
			{
				return 0;
			}
		}

	}




