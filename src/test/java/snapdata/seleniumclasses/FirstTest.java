package snapdata.seleniumclasses;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.Assert;

public class FirstTest {
  @Test
  public void f() {
	  System.out.println("This is test method");
	  Assert.assertEquals("test", "test");
  }
  
  @Test
  public void f1() {
	  System.out.println("This is test method 1");
	  Assert.assertEquals("test", "test");
  }
  @BeforeMethod
  public void beforeMethod() {
	  System.out.println("This is before method");
  }

  @AfterMethod
  public void afterMethod() {
	  System.out.println("This is after method");
  }

}
