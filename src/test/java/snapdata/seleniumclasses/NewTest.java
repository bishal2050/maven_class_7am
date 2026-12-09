package snapdata.seleniumclasses;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.Assert;
import org.testng.annotations.AfterClass;

public class NewTest {
  @Test
  public void f() {
	  System.out.println("This is test method");
	  Assert.assertEquals("test", "test");
  }
  
  @Test
  public void f1() {
	  System.out.println("This is test method 1");
	  Assert.assertTrue(true);
  }
  
  @BeforeClass
  public void beforeClass() {
	  System.out.println("This is before class");
  }

  @AfterClass
  public void afterClass() {
	  System.out.println("This is after class");
  }

}
