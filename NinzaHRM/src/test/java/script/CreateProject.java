package script;
import java.util.HashMap;
import java.util.Map;

import org.json.simple.parser.ParseException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.Test;

import Baseclass.BaseClass;
import GenericUtility.ExcelUtility;
import GenericUtility.FileUtility;
import GenericUtility.JavaUtility;
import GenericUtility.JsonFile;
import GenericUtility.WebDriverUtility;
import POM.CreateProjectTest;
import POM.LoginPage;

public class CreateProject extends BaseClass{
	@Test
	
	public void createData() throws Throwable, Throwable {
		
		
		
		
	    
	    //CreateProjectTest ex=new CreateProjectTest(driver);
	    
		String project=ex.extractProject("NinzaHRM")+jv.getRandomNumber();
		String manager=ex.extractManager("NinzaHRM")+jv.getRandomNumber();
		String employee=ex.extractEmployees("NinzaHRM")+jv.getRandomNumber();
		String emailId=ex.extractEmployees("NinzaHRM")+"@"+ex.extractMailID("NinzaHRM");
		String phone=ex.extractPhone("NinzaHRM")+jv.getRandomNumber();
		String username=ex.extractEmployees("NinzaHRM");
		String designation=ex.extractDesignation("NinzaHRM");
		int experience=jv.getRandomExperience();
		String exp=String.valueOf(experience);
		CreateProjectTest cp=new CreateProjectTest(driver);
		cp.newProject(project, manager);
		
		
		
		cp.newEmployee(employee,emailId,phone,username,designation,exp);
		cp.selectProject(project);
		
		
		
	}

}
