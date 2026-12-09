package snapdata.seleniumclasses;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.edge.EdgeDriver;

import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class LoginTest {
	WebDriver driver;
	WebElement nav_login, username_field, password_field, login_button;
  @Test
  public void testlogin() {
	  	nav_login = driver.findElement(By.id("login2")); // driver needs to find the element by id and store it in the variable
		nav_login.click(); // driver needs to click on the element stored in the variable
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		username_field = driver.findElement(By.id("loginusername"));
		username_field.sendKeys("testmorning");
		password_field = driver.findElement(By.id("loginpassword"));
		password_field.sendKeys("test123");
		login_button = driver.findElement(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]"));
		login_button.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Actions actions = new Actions(driver);
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement welcome_message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));
		String welcome_text = welcome_message.getText();
		Assert.assertEquals(welcome_text, "Welcome testmorning");
		
		}
  
  @Test
  public void testnegativelogin() {
	  	nav_login = driver.findElement(By.id("login2")); // driver needs to find the element by id and store it in the variable
		nav_login.click(); // driver needs to click on the element stored in the variable
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		username_field = driver.findElement(By.id("loginusername"));
		username_field.sendKeys("testmorning");
		password_field = driver.findElement(By.id("loginpassword"));
		password_field.sendKeys("test");
		login_button = driver.findElement(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]"));
		login_button.click();
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} // wait for 2 seconds to allow the alert to appear
		String message = driver.switchTo().alert().getText();
		driver.switchTo().alert().accept();
		Assert.assertEquals(message, "Wrong password.");
		  }
  @BeforeMethod
  public void beforeMethod() {
	  driver = new EdgeDriver();
	  driver.get("https://demoblaze.com/");// get the url and enter into the url field
	  driver.manage().window().maximize();// maximize the window
  }

  @AfterMethod
  public void afterMethod() {
	  driver.close(); // close the browser
	  
  }

}
