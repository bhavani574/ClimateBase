package cb.fileUtility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	
	private static final String FILE_PATH = "/ClimatebaseProject/TestDatas/TestDataCB.xlsx";
	
	
	public String getDataFromExcel(String sheet, int rowNum, int cellNum) throws Throwable {

		FileInputStream fis = new FileInputStream("./testDatas/TestDataCB.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheet).getRow(rowNum).getCell(cellNum).getStringCellValue();
		wb.close();
		return data;
		}

		public int getNumericFromExcel(String sheet, int rowNum, int cellNum) throws Throwable {

		FileInputStream fis = new FileInputStream("./testDatas/TestDataCB.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		int data = (int) wb.getSheet(sheet).getRow(rowNum).getCell(cellNum).getNumericCellValue();
		wb.close();
		return data;
		}

		public int getRowCount(String sheetName) throws Throwable {
		FileInputStream fis = new FileInputStream("./testDatas/TestDataCB.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		int rowCount = wb.getSheet(sheetName).getLastRowNum();
		wb.close();
		return rowCount;
		}

		public int getCellCount(String sheetName, int row) throws Throwable {
		FileInputStream fis = new FileInputStream("./testDatas/TestDataCB.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		int cellCount = wb.getSheet(sheetName).getRow(row).getLastCellNum();
		wb.close();
		return cellCount;

		}

		public void setDataIntoExcel(String sheetName, int rowNum, int cellNum,String data) throws Throwable {
			FileInputStream fis = new FileInputStream("./TestDatas/TestDataCB.xlsx");
			Workbook wb = WorkbookFactory.create(fis);
			Sheet sh=wb.getSheet(sheetName);
			Row row=sh.getRow(rowNum);
			Cell cel=row.createCell(cellNum);
			cel.setCellValue(data);
			FileOutputStream fos = new FileOutputStream("./TestDatas/TestDataCB.xlsx");
			wb.write(fos);
			wb.close();
			}
		
		
		// Write signup data (Email + Password) to Excel
	    public static void writeSignupData(String email, String password) {
	        try {
	            File file = new File(FILE_PATH);
	            Workbook workbook;
	            Sheet sheet;

	            if (file.exists()) {
	                FileInputStream fis = new FileInputStream(file);
	                workbook = new XSSFWorkbook(fis);
	                sheet = workbook.getSheet("Users");
	                if (sheet == null) {
	                    sheet = workbook.createSheet("Users");
	                }
	                fis.close();
	            } else {
	                workbook = new XSSFWorkbook();
	                sheet = workbook.createSheet("Users");
	                // Create header row if file is new
	                Row header = sheet.createRow(0);
	                header.createCell(0).setCellValue("Email");
	                header.createCell(1).setCellValue("Password");
	            }

	            // Append new row at the end
	            int lastRow = sheet.getLastRowNum();
	            Row newRow = sheet.createRow(lastRow + 1);
	            newRow.createCell(0).setCellValue(email);
	            newRow.createCell(1).setCellValue(password);

	            FileOutputStream fos = new FileOutputStream(FILE_PATH);
	            workbook.write(fos);
	            workbook.close();
	            fos.close();
	            System.out.println("Signup data saved: " + email + " | " + password);

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	   
	    // Fetch latest Email + Password
	    public static String[] getLatestCredentials() {
	        String[] data = new String[2];
	        try {
	            FileInputStream fis = new FileInputStream(FILE_PATH);
	            Workbook workbook = new XSSFWorkbook(fis);
	            Sheet sheet = workbook.getSheet("Users");

	            int lastRow = sheet.getLastRowNum();
	            Row row = sheet.getRow(lastRow);

	            data[0] = row.getCell(0).getStringCellValue(); // Email
	            data[1] = row.getCell(1).getStringCellValue(); // Password

	            workbook.close();
	            fis.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return data;
	    }
		
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			

		
		public static Object[][] getData(String sheetName) throws Exception {
		FileInputStream fis = new FileInputStream("./testDatas/TestDataCB.xlsx"); // Update path as needed
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sheet = wb.getSheet(sheetName);

		int rowCount = sheet.getPhysicalNumberOfRows();
		int colCount = sheet.getRow(0).getPhysicalNumberOfCells();

		Object[][] data = new Object[rowCount - 1][colCount];

		for (int i = 1; i < rowCount; i++) {
		Row row = sheet.getRow(i);
		for (int j = 0; j < colCount; j++) {
		data[i - 1][j] = row.getCell(j).toString();
		}
		}

		wb.close();
		fis.close();
		return data;
		}

		}


	
	
	
	
	
	
	
	
	
	
	

	
	
	
	
	
	
	
	
	
//	public String getDataFromExcel(String sheetName,int rowNum, int celNum) throws Throwable
//	{
//		FileInputStream fis=new FileInputStream("./testData/Testcases.xlsx");
//		 Workbook wb=WorkbookFactory.create(fis);
//		 String data=wb.getSheet(sheetName).getRow(rowNum).getCell(celNum).getStringCellValue();
//		 return data;
//	}
//	public int getRowCount(String sheetName) throws Throwable
//	{
//		FileInputStream fis=new FileInputStream("./testData/Testcases.xlsx");
//		 Workbook wb=WorkbookFactory.create(fis);
//		 int rowCount=wb.getSheet(sheetName).getLastRowNum();
//		 wb.close();
//		 return rowCount;
//	}
//	public void getDataIntoExcel(String sheetName, int rowNum, int cellNum, String data) throws Throwable
//	{
//		FileInputStream fis=new FileInputStream("./testData/Testcases.xlsx");
//		 Workbook wb=WorkbookFactory.create(fis);
//		 wb.getSheet(sheetName).getRow(rowNum).createCell(cellNum);
//		 FileOutputStream fos=new FileOutputStream("./testData/Testcases.xlsx");
//		 wb.write(fos);
//		 wb.close();
//	}
//	public int getCellCount(String sheetName) throws Throwable
//	{
//		FileInputStream fis=new FileInputStream("./testData/Testcases.xlsx");
//		 Workbook wb=WorkbookFactory.create(fis);
//		 int rowCount=wb.getSheet(sheetName).getLastRowNum();
//		 wb.close();
//		 return rowCount;
//	}
//
//}
