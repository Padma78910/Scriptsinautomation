package com.ExcelOperations;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteOperationExamples {

	public static void main(String[] args) throws IOException {

		
		FileInputStream excelTestDataFile = new FileInputStream("C:\\Users\\CHIKKY\\OneDrive\\Desktop\\corejava\\Core\\src\\com\\ExcelOperations\\ExcelData.xlsx");
		XSSFWorkbook excelWorkbook = new XSSFWorkbook(excelTestDataFile);
		
		XSSFSheet workbookSheet = excelWorkbook.createSheet("JAggdrtd");
		XSSFRow sheetOfRow = workbookSheet.createRow(6);
	    XSSFCell RowOfCell = sheetOfRow.createCell(4);
	    RowOfCell.setCellValue("yg8y8rdyy8");
	    
	    FileOutputStream SaveExcelTestDataFile = new FileOutputStream("C:\\Users\\CHIKKY\\OneDrive\\Desktop\\corejava\\Core\\src\\com\\ExcelOperations\\ExcelData.xlsx");
	    excelWorkbook.write(SaveExcelTestDataFile);
		
		
		
	}

}
