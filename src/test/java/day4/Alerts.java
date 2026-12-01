package day4;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Browser.NewContextOptions;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Alerts {
	public static void main(String[] args) {
		Playwright playwright = Playwright.create();
		Page page = playwright.chromium().launch(new LaunchOptions().setHeadless(false))
				.newContext(new Browser.NewContextOptions().setHttpCredentials("admin", "admin")).newPage();
		page.navigate("https://google.com");

		Locator buttons = page.locator("text='click me'");
		//to click on OK button
		page.onceDialog(alert -> {
			System.out.println(alert.message());
			alert.accept();
		});
		buttons.first().click();
		//to click on cancel button
		page.onceDialog(alert -> {
			System.out.println(alert.message());
			alert.dismiss();
		});
		buttons.nth(1).click();
		//to pass the value
		page.onceDialog(alert -> {
			System.out.println(alert.message());
			System.out.println(alert.defaultValue());
			alert.accept("jeevan");
		});
		buttons.last().click();
	}
}
