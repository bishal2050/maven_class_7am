package pages;

import org.openqa.selenium.WebDriver;
import locators.MainLocators;

public class LoginPage {
	WebDriver driver;
	MainLocators lc = new MainLocators();
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		
		
	}
	
	public void login(String username, String password) {
		driver.findElement(lc.nav_login).click();
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
		driver.findElement(lc.username_field).sendKeys(username);
		driver.findElement(lc.password_field).sendKeys(password);
		driver.findElement(lc.login_button).click();
	}

}
