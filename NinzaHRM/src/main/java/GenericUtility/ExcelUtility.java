package GenericUtility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	public String extractProject(String sheet) throws Throwable {
		FileInputStream fis=new FileInputStream("./TestData/FacebookTesData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet(sheet);
		Row rw=sh.getRow(1);
		String project=rw.getCell(0).toString();
		return project;
		
	}
	public String extractEmployee(String sheet) throws Throwable {
		FileInputStream fis=new FileInputStream("./TestData/FacebookTesData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet(sheet);
		Row rw=sh.getRow(1);
		String employee=rw.getCell(1).toString();
		return employee;
		
	}
	
	public String extractManager(String sheet) throws Throwable {
		FileInputStream fis=new FileInputStream("./TestData/FacebookTesData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet(sheet);
		Row rw=sh.getRow(1);
		String manager=rw.getCell(2).toString();
		return manager;
	

}
	public String extractEmployees(String sheet) throws Throwable {
		FileInputStream fis=new FileInputStream("./TestData/FacebookTesData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet(sheet);
		Row rw=sh.getRow(1);
		String employee=rw.getCell(3).toString();
		return employee;
		
	}
	public String extractMailID(String sheet) throws Throwable {
		FileInputStream fis=new FileInputStream("./TestData/FacebookTesData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet(sheet);
		Row rw=sh.getRow(1);
		String employee=rw.getCell(4).toString();
		return employee;
		
	}
	public String extractPhone(String sheet) throws Throwable {
		FileInputStream fis=new FileInputStream("./TestData/FacebookTesData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet(sheet);
		Row rw=sh.getRow(1);
		String employee=rw.getCell(5).toString();
		return employee;
		
	}
	public String extractDesignation(String sheet) throws Throwable {
		FileInputStream fis=new FileInputStream("./TestData/FacebookTesData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet(sheet);
		Row rw=sh.getRow(1);
		String employee=rw.getCell(6).toString();
		return employee;
		
	}
	}
