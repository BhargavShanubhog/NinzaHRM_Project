package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
	}
	@FindBy(id="username")
	private WebElement un;
	
	@FindBy(id="inputPassword")
	private WebElement pwd;
	
	@FindBy(xpath="//button[text()='Sign in']")
	private WebElement signin;
	public WebElement getUn() {
		return un;
	}

	public WebElement getPwd() {
		return pwd;
	}

	public WebElement getSignin() {
		return signin;
	}
	
	public void SignIn(String us,String ps) {
		if (us == null || ps == null) {
	        throw new IllegalArgumentException("Username and password must not be null");
	    }
		un.sendKeys(us);
		pwd.sendKeys(ps);
		signin.click();
		
		
		
	}
	
	

}
