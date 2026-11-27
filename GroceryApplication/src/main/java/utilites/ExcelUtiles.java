package utilites;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import constant.Constant;

public class ExcelUtiles {
	
	static FileInputStream f; 
 	static XSSFWorkbook w; 
 	static XSSFSheet sh; 
  
 	public static String readStringData(int row, int col,String sheet) throws IOException { 
 		f = new FileInputStream(Constant.EXCELDATA); 
 		w = new XSSFWorkbook(f); 
 		sh = w.getSheet(sheet); 
 		XSSFRow r = sh.getRow(row); 
 		XSSFCell c = r.getCell(col); 
 		 DataFormatter formatter = new DataFormatter();
 	//	return c.getStringCellValue(); 

 	    return formatter.formatCellValue(c);
  
 	} 
  
 	public static String readIntegerData(int row, int col,String sheet) throws IOException { 
 		f = new FileInputStream(Constant.EXCELDATA); 
 		w = new XSSFWorkbook(f); 
 		sh = w.getSheet(sheet); 
 		XSSFRow r = sh.getRow(row); 
 		XSSFCell c = r.getCell(col); 
 		int val =   (int) c.getNumericCellValue();  //convert double to int using typecasting 
 		return String.valueOf(val);   //convert int to string using valueOf() method 
 		 

	}

}
