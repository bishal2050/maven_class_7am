package snapdata.seleniumclasses;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertHandling {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");// get the url and enter into the url field
		driver.manage().window().maximize();// maximize the window
		Thread.sleep(5000);
		WebElement nav_ok, ok_button, nav_confirm, confirm_button, nav_prompt, prompt_button;
		Alert alt;
		nav_ok = driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[1]/a"));
		nav_ok.click();
		ok_button = driver.findElement(By.xpath("//*[@id=\"OKTab\"]/button"));
		ok_button.click();
		Thread.sleep(3000);
		alt = driver.switchTo().alert();
		alt.accept();
		nav_confirm = driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[2]/a"));
		nav_confirm.click();
		confirm_button = driver.findElement(By.xpath("//*[@id=\"CancelTab\"]/button"));
		confirm_button.click();
		Thread.sleep(3000);
		driver.switchTo().alert().dismiss();
		nav_prompt = driver.findElement(By.linkText("Alert with Textbox"));
		nav_prompt.click();
		prompt_button = driver.findElement(By.xpath("//*[@id=\"Textbox\"]/button"));
		prompt_button.click();
		Thread.sleep(3000);
		driver.switchTo().alert().sendKeys("Test");
		driver.switchTo().alert().accept();
		Thread.sleep(3000);
		driver.quit();
	}

}
