package Utility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtils 
{
	private static Workbook workbook;
	

    // Load Excel File (supports .xls and xlsx)
    public static void loadExcel(String filePath) {
        try {
           // filePath = excelPath;
            FileInputStream fis = new FileInputStream(filePath);
            workbook = WorkbookFactory.create(fis);
        } catch (IOException e) {
        	throw new RuntimeException("X Failed to load excel file: " +filePath, e);  
        }
    }
    //get row count (excluding header row)
    public static int getRowCount(String sheetname) {
    	Sheet sheet = workbook.getSheet(sheetname);
    	return sheet.getLastRowNum();
    	//return workbook.getSheet(sheetname).getLastRowNum();
    }
    // Get column count
    public static int getColumnCount(String sheetname) {
       // return workbook.getSheet(sheetname).getRow(0).getLastCellNum();
        Sheet sheet = workbook.getSheet(sheetname);
        return sheet.getRow(0).getLastCellNum();
        }
    //get single cell data
    public static String getData(String sheetname, int row, int col) {
    	if (workbook==null) {
    		throw new IllegalStateException(" Excel file not loaded. call loadExcel() file first");
        }
    		Sheet sheet = workbook.getSheet(sheetname);
    		Row r= sheet.getRow(row);
    		Cell cell = r.getCell(col);
    		DataFormatter formatter = new DataFormatter();
    		return formatter.formatCellValue(cell);
    }
    //Read entire sheet into 2D array(for DataProvider)
    public static Object[][] getSheetData (String sheetname){
    	if (workbook==null) {
    		throw new IllegalStateException(" Excel file not loaded. call loadExcel() file first");
        }
    		Sheet sheet = workbook.getSheet(sheetname);
    		int rowcount = sheet.getLastRowNum();
    		int colcount = sheet.getRow(0).getLastCellNum();
    		Object[][] data = new Object[rowcount][colcount];
    		DataFormatter formatter = new DataFormatter();
    	 // Start from row 1 (skip header)
    		for(int i=1; i<=rowcount; i++) {
    			Row row =sheet.getRow(i);
    			for(int j=0; j<colcount; j++) {
    				Cell cell=row.getCell(j);
    				data[i-1][j]=formatter.formatCellValue(cell);
    			}
    		}
    			
    	return data;
    	

    }
    
}
