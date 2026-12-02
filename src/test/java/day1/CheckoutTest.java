package day1;

import com.microsoft.playwright.*;

import pages.LoginPage;

import org.testng.annotations.Test;

import static org.testng.Assert.*;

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
