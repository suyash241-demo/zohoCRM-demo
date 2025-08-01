package ui;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class NewTest {
  @Test
  public void f() {
	  System.out.println("This is the first test case");
  }
  @BeforeMethod
  public void beforeMethod() {
	  System.out.println("Login Successful");
  }

  @AfterMethod
  public void afterMethod() {
	  System.out.println("Logout Successful");
  }

}
