package com.utility;



import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;



public class ReadExcelData {
	
	public static String getParticularRowData(int rowValue, int columnValue) {
		String data=null;
		try {
			File file= new File("C:\\Users\\mahag\\OneDrive\\文档\\JAVA\\DataDriven_IPT.xlsx");
           Workbook book = new XSSFWorkbook(file);
		 Sheet sheet = book.getSheet("Sheet1");
		 Row row = sheet.getRow(rowValue);
		 Cell cell=row.getCell(columnValue);
     //     String data =cell.getStringCellValue();
	  //   System.out.println(data);
		 
		 //FORMAT EVERY CELL INTO STRING BECAUSE IT IS A NUMBER
		 
		 DataFormatter dataformat= new DataFormatter();
		  data=dataformat.formatCellValue(cell);
		 System.out.println(data);
	} catch (Exception e) {
		e.printStackTrace();
	}
		return data;
	}
	public static void getAllData (){
		try {
			File file = new File("C:\\Users\\mahag\\OneDrive\\文档\\JAVA\\DataDriven_IPT.xlsx");
			Workbook book=new XSSFWorkbook(file);
			Sheet sheet = book.getSheet("Sheet1");
			
			int lastRowCount = sheet.getLastRowNum();
			System.out.println("No of Rows: "+lastRowCount);
			
			short lastCellCount = sheet.getRow(0).getLastCellNum();
			System.out.println("No of Columns: "+lastCellCount);
			
			for (int i = 0; i <= lastRowCount; i++) {
				Row row = sheet.getRow(i);
				for (int j = 0; j < lastCellCount; j++) {
					Cell cell = row.getCell(j);
					//Formatting
					DataFormatter dataFormat = new DataFormatter();
					String data = dataFormat.formatCellValue(cell);
					System.out.println(data);
				} 
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public static void writeData() {
		try {
			
			File file = new File("\"C:\\Users\\mahag\\AppData\\Local\\Packages\\5319275A.WhatsAppDesktop_cv1g1gvanyjgm\\LocalState\\sessions\\119AA37DC3B774716A0CDA6182D68D7FED5537C9\\transfers\\2026-06\\DataDriven_IPT.xlsx\"");
			FileInputStream fileInput = new FileInputStream(file);
			Workbook book = new XSSFWorkbook (fileInput);
			book.createSheet("DATA").createRow(0).createCell(0).setCellValue("null");
	      //	book.createSheet("DATA").createRow(0).createCell(0).setCellValue("maha");
			FileOutputStream fileOutput = new FileOutputStream(file);
	    	book.write(fileOutput);
	    	System.out.println("****Successfully created*****");
			
			
		} catch (Exception e) {
			e.printStackTrace();	
			}
		
	}
	public static  String getRowData(int rowValue, int columnValue) {
		try {
			File file= new File("C:\\\\Users\\\\mahag\\\\OneDrive\\\\文档\\\\JAVA\\\\DataDriven_IPT.xlsx");
			Workbook book = new XSSFWorkbook (file);
			Sheet sheet = book.getSheet("youtube");
			Row row = sheet.getRow(rowValue);
			Cell cell=row.getCell(columnValue);
			DataFormatter dataformat= new DataFormatter();
			   String data = dataformat.formatCellValue(cell);
			
		}
		
		  catch (Exception e) {
			e.printStackTrace();
		} 
	return null;
	}
	
	public static void main(String[]args) {
		writeData();
	}

}
