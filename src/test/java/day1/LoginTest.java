package day1;

import com.microsoft.playwright.*;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class LoginTest {
	@Test

	public void testLoginAndCheckout() throws InterruptedException {
		try (Playwright playwright = Playwright.create()) {
			Browser browser = playwright.chromium()
					.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(10));
			Page page = browser.newPage();
			page.navigate("https://www.saucedemo.com/");
			page.fill("#user-name", "standard_user");

			page.fill("#password", "secret_sauce");

			page.click("#login-button");

			assertTrue(page.url().contains("inventory"));

			page.click("#add-to-cart-sauce-labs-backpack");

			page.click(".shopping_cart_link");

			page.click("#checkout");

			System.out.println("Test Passed - Checkout page reached");
			browser.close();
		}
	}
}
