package snapdata.seleniumclasses;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.ElementNotInteractableException;

public class Exception_Handling {
	

	public static void main(String[] args) throws InterruptedException {
		
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoblaze.com/");// get the url and enter into the url field
		driver.manage().window().maximize();// maximize the window
		WebElement nav_login, username_field, password_field, login_button;
		try {
			
			try {
				nav_login = driver.findElement(By.id("login2")); // driver needs to find the element by id and store it in the variable
				nav_login.click(); // driver needs to click on the element stored in the variable
				username_field = driver.findElement(By.id("loginusername"));
				username_field.sendKeys("testmorning");
				password_field = driver.findElement(By.id("loginpassword"));
				password_field.sendKeys("test123");
				login_button = driver.findElement(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]"));
				login_button.click();
				Thread.sleep(Duration.ofSeconds(3));
				driver.close();
			} catch(ElementNotInteractableException e) {
				System.out.println("Element is not interactable");
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				username_field = driver.findElement(By.id("loginusername"));
				username_field.sendKeys("testmorning");
				password_field = driver.findElement(By.id("loginpasswor"));
				password_field.sendKeys("test123");
				login_button = driver.findElement(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]"));
				login_button.click();
				Thread.sleep(Duration.ofSeconds(3));
				driver.close();
				
			}
			
		}
		catch (Exception e) {
			System.out.println("Exception is handled "+e);
			driver.quit();
			
			
		}
	}

}
