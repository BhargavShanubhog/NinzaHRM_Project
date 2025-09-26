package POM;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CreateProjectTest {
	WebDriver driver;
	public CreateProjectTest(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
		
	}
	
	
	@FindBy(linkText="Projects")
	private WebElement projects;
	
	@FindBy(xpath="//span[text()='Create Project']")
	private WebElement cp;
	
	@FindBy(name="projectName")
	private WebElement pn;
	
	@FindBy(name="createdBy")
	private WebElement pm;
	
	@FindBy(xpath="//label[text()='Project Status* ']/following-sibling::select")
	private WebElement select;
	
	@FindBy(xpath="//input[@value='Add Project']")
	private WebElement button;
	
	@FindBy(xpath="//div[@class='Toastify__toast Toastify__toast--success']")
	private WebElement not;
	
	@FindBy(xpath="//a[text()='Employees']")
	private WebElement emp;
	
	@FindBy(xpath="//span[text()='Add New Employee']")//(//i[@class='material-icons'])[1]
	private WebElement add;
	
	
	
	
	@FindBy(xpath="//div[@class='form-group']/child::label[text()='Name*']/following-sibling::input[@class='form-control']")
	private WebElement name;
	
	@FindBy(xpath="//div[@class='form-group']/child::label[text()='Email*']/following-sibling::input[@class='form-control']") //
	private WebElement email;
	
	@FindBy(xpath="//div[@class='form-group']/child::label[text()='Phone*']/following-sibling::input[@class='form-control']")
	private WebElement phone;
	
	@FindBy(xpath="//div[@class='form-group']/child::label[text()='Username*']/following-sibling::input[@class='form-control']")
	private WebElement username;
	
	@FindBy(xpath="//div[@class='form-group']/child::label[text()='Designation*']/following-sibling::input[@class='form-control']")
	private WebElement designation;
	
	@FindBy(xpath="//div[@class='form-group']/child::label[text()='Experience*']/following-sibling::input[@class='form-control']")
	private WebElement experience;
	
	@FindBy(xpath="//select[@name='project']")
	private WebElement proj;
	
	
	@FindBy(xpath="//input[@value='Add']")
	private WebElement addition;
	
	@FindBy(xpath="//label[text()='Project Status* ']/following-sibling::select/option[text()='OnGoing']")
	private WebElement status;
	
	public void newProject(String Name, String Manager) throws Throwable {
		projects.click();
		cp.click();
		pn.sendKeys(Name);
		pm.sendKeys(Manager);
		
		
		Select s=new Select(select);
		s.selectByVisibleText(status.getText());
		button.click();
		
		
		
		
		
	}
	public void newEmployee(String employee,String emailId,String Phone,String Username,String Designation,String Experience) {
		
		emp.click();
		
		add.click();
		if (name.isEnabled()) {
		   
		name.sendKeys(employee);
		}
		email.sendKeys(emailId);
		phone.sendKeys(Phone);
		username.sendKeys(Username);
		designation.sendKeys(Designation);
		experience.sendKeys(Experience);
		
		
		
		
		
		
		
	}
	
	public void selectProject(String Project) {
		Select s=new Select(proj);
		s.selectByVisibleText(Project);
		
		addition.click();
		System.out.println("Completed"+" = "+Project);
		driver.quit();
		
	}
	
	

}
