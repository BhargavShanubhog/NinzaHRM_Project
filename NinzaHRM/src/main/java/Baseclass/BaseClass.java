package Baseclass;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.beust.jcommander.Parameter;

import GenericUtility.ExcelUtility;
import GenericUtility.JsonFile;
import POM.CreateProjectTest;
import POM.Homepage;
import POM.LoginPage;
//import GenericUtility.DataBaseUtility;
import GenericUtility.FileUtility;
import GenericUtility.JavaUtility;
//import generic.UtilityClassObjects;
import GenericUtility.WebDriverUtility;

public class BaseClass {
	public JsonFile k=new JsonFile();
	public FileUtility f=new FileUtility();
	public ExcelUtility ex=new ExcelUtility();
	
	public WebDriverUtility w=new WebDriverUtility();
	public JavaUtility jv=new JavaUtility();
	
	
	public WebDriver driver=null;
	public static WebDriver sdriver=null;
	
	
	@BeforeSuite(groups= {"smokeTest","regressionTest"})
	public void configBS() {
		System.out.println("Connect to DB, Report Config");
		
		
	}
	
	/*@Parameters("BROWSER")
	@BeforeClass(groups= {"smokeTest","regressionTest"})
	public void configBC(String browser) throws Throwable {
		System.out.println("launch the browser");
		String BROWSER =browser;
		if(BROWSER.equalsIgnoreCase("chrome"))
		{
			driver=new ChromeDriver();
		}
		else if(BROWSER.equalsIgnoreCase("firefox"))
		{
			driver=new FirefoxDriver();
		}
		else if(BROWSER.equalsIgnoreCase("edge"))
		{
			driver=new EdgeDriver();
		}
		else
		{
			driver=new ChromeDriver();
		}
		
	}*/
	
	@BeforeClass(groups= {"smokeTest","regressionTest"})
	public void configBC() throws Throwable {
		System.out.println("launch the browser");
		String BROWSER = System.getProperty("browser",f.getDataFromProperties("browser"));
		
		if(BROWSER.equalsIgnoreCase("chrome"))
		{
			ChromeOptions options = new ChromeOptions();
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-popup-blocking");

            // Optional: disable password manager & credentials
            Map<String, Object> prefs = new HashMap<>();
            prefs.put("credentials_enable_service", false);
            prefs.put("profile.password_manager_enabled", false);
            prefs.put("profile.password_manager_leak_detection", false);
            prefs.put("profile.default_content_setting_values.notifications", 2);
            options.setExperimentalOption("prefs", prefs); 
			driver=new ChromeDriver(options);
		}
		else if(BROWSER.equalsIgnoreCase("firefox"))
		{
			FirefoxOptions options = new FirefoxOptions();
            options.addPreference("dom.webnotifications.enabled", false);
            options.addPreference("dom.push.enabled", false);
			driver=new FirefoxDriver(options);
		}
		else if(BROWSER.equalsIgnoreCase("edge"))
		{
			EdgeOptions options = new EdgeOptions();
            options.addArguments("--disable-notifications");

            Map<String, Object> edgePrefs = new HashMap<>();
            edgePrefs.put("profile.default_content_setting_values.notifications", 2);
            options.setExperimentalOption("prefs", edgePrefs);
			driver=new EdgeDriver(options);
		}
		else
		{
			driver=new ChromeDriver();
		}
		CreateProjectTest ex=new CreateProjectTest(driver);
		driver.manage().window().maximize();
		sdriver=driver;
		//UtilityClassObjects.setDriver(driver);
		
	}
	
	
		
	
	
		
	
	
	@BeforeMethod(groups= {"smokeTest","regressionTest"})
	public void configBM() throws Throwable {
		System.out.println("Login");
		String URL = System.getProperty("url",f.getDataFromProperties("url"));
		String USERNAME = System.getProperty("username",f.getDataFromProperties("username"));
		String PASSWORD = System.getProperty("password",f.getDataFromProperties("password"));
         driver.get(URL);
		
		driver.manage().window().maximize();
		w.Implicit(driver);
		LoginPage l=new LoginPage(driver);
		l.SignIn(USERNAME, PASSWORD);
		
		
	}
	@AfterMethod(groups= {"smokeTest","regressionTest"})
	public void configAM() throws Throwable {
		System.out.println("Logout");
		
	}
	
	@AfterClass(groups= {"smokeTest","regressionTest"})
	public void configAC() {
		System.out.println("close the browser");
		driver.quit();
	}
	
	@AfterSuite(groups= {"smokeTest","regressionTest"})
	public void configAS() {
		System.out.println("close DB, report config");
		
	}

	
	

}
