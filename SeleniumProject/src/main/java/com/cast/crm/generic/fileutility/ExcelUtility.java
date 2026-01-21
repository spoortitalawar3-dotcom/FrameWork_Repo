package com.cast.crm.generic.fileutility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	public String getDataFromExcel(String sheetName,int rownum,int celnum) throws Throwable
	{
	   FileInputStream fis=new FileInputStream("./testdata/Tekpypractice1.xlsx");
	  Workbook wb = WorkbookFactory.create(fis);
	  String data=wb.getSheet(sheetName).getRow(rownum).getCell(celnum).getStringCellValue();
	  wb.close();
		return data;
	}
	public int getRowcount(String sheetname) throws Throwable
	{
		FileInputStream fis=new FileInputStream("./testdata/Tekpypractice1.xlsx");
		  Workbook wb = WorkbookFactory.create(fis);
		  int count = wb.getSheet(sheetname).getLastRowNum();
		  wb.close();
	     return count;
	     
	}
	public void setDataIntoExcel(String sheetName,int rownum,int celnum) throws Throwable
	{
		FileInputStream fis=new FileInputStream("./testdata/Tekpypractice1.xlsx");
		  Workbook wb = WorkbookFactory.create(fis);
		  wb.getSheet(sheetName).getRow(rownum).createCell(celnum);
		  FileOutputStream fos=new FileOutputStream("./testdata/Tekpypractice1.xlsx");
		  wb.write(fos);
		  wb.close();
	}

}
