package day1;

import com.microsoft.playwright.*;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

class LoginPage {
	  Page page;
	  String username = "#user-name";
	  String password = "#password";
	  String loginBtn = "#login-button";

	  public LoginPage(Page page) {
	    this.page = page;
	  }

	  public void login(String user, String pass) {
	    page.fill(username, user);
	    page.fill(password, pass);
	    page.click(loginBtn);
	  }
	}
public class CheckoutTest {
  @Test
  public void testCheckoutFlow() {
    try (Playwright playwright = Playwright.create()) {
      Browser browser = playwright.chromium().launch(
        new BrowserType.LaunchOptions().setHeadless(false));
      Page page = browser.newPage();
      page.navigate("https://www.saucedemo.com/");
      LoginPage login = new LoginPage(page);
      login.login("standard_user", "secret_sauce");
      assertTrue(page.url().contains("inventory"));
      System.out.println("POM TEST PASSED");
      browser.close();
    }
  }
}
