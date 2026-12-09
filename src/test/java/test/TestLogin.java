package test;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

import java.time.Duration;

import org.openqa.selenium.*;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pages.LoginPage;
import utilities.CsvDataReader;

public class TestLogin {
	WebDriver driver;

	@DataProvider(name = "loginData")
	public Object[][] loginData() {
		return CsvDataReader.readCsv("testdata/login.csv");
	}

	@Test(dataProvider = "loginData")
	public void loginTest(String username, String password, String expectedResult, String expectedMessage) {
		LoginPage lp = new LoginPage(driver);
		lp.login(username, password);

		if ("success".equalsIgnoreCase(expectedResult)) {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement welcomeMessage = wait.until(
					ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));
			Assert.assertEquals(welcomeMessage.getText(), expectedMessage);
		} else {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			Alert alert = wait.until(ExpectedConditions.alertIsPresent());
			Assert.assertEquals(alert.getText(), expectedMessage);
			alert.accept();
		}
	}
  
  @BeforeMethod
  public void beforeTest() {
	  driver = new EdgeDriver();
	  driver.get("https://demoblaze.com/");
	  driver.manage().window().maximize();
  }

  @AfterMethod
  public void afterTest() {
	  System.out.println("Test completed");
	  driver.quit();
  }

}