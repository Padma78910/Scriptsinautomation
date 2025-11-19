package com.ExcelOperations;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class ReadOperationsExamples {

	public static void main(String[] args) throws IOException {
		FileInputStream excelTestDataFile = new FileInputStream("C:\\EclipseWorkspace\\Core\\src\\com\\ExcelOperations\\ExcelData.xlsx");
     
		    XSSFWorkbook excelworkbook = new XSSFWorkbook(excelTestDataFile);
				XSSFSheet workbooksheet=excelworkbook.getSheet("Sheet1");
				
				XSSFRow SheetOfRow=workbooksheet.getRow(0);
				
				XSSFCell rowOfCell=SheetOfRow.getCell(0);
				
				String testData=rowOfCell.getStringCellValue();
				System.out.println(testData);
			}
		    
	
		
	}


