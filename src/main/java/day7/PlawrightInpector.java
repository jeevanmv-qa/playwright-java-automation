package day7;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PlawrightInpector {
 public static void main(String[] args) {
	Playwright playwright = Playwright.create();
	Browser browser = playwright.chromium().launch(new LaunchOptions().setHeadless(false));
	Page page = browser.newContext().newPage();
	page.navigate("https://facebook.com");
	page.pause();//act like check point fot playwright inspector 
}
}
