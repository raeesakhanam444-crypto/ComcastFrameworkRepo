package com.comcast.crm.generic.fileUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	public String getDataFromExcel(String sheetName, int rowNum, int celNum) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis1  = new FileInputStream("./testdata(testscriptdata)/Excel3rd.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		String data = wb.getSheet(sheetName).getRow(rowNum).getCell(celNum).getStringCellValue();
		wb.close();
		return data; //it will get the cell value
	}
public int getRowCount(String sheetName) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis1  = new FileInputStream("./testdata(testscriptdata)/Excel3rd.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		int rowCount= wb.getSheet(sheetName).getLastRowNum();
		return rowCount; // It will get row Count, no.of rows
	}
public void setDataIntoExcel(String sheetName, int rowNum, int celNum, String data) throws EncryptedDocumentException, IOException {
	
	FileInputStream fis1  = new FileInputStream("./testdata(testscriptdata)/Excel3rd.xlsx");
	Workbook wb = WorkbookFactory.create(fis1);
	 wb.getSheet(sheetName).getRow(rowNum).createCell(celNum);
	 //opening the excel in the write mode
	 FileOutputStream fos = new FileOutputStream("./testdata(testscriptdata)/Excel3rd.xlsx");
	 wb.write(fos);
	 wb.close();

}

}
