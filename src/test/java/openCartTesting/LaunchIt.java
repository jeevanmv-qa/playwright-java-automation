package openCartTesting;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Page.GetByRoleOptions;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

public class LaunchIt {
 public static void main(String[] args) {
	Playwright playwright = Playwright.create();
	
	 Browser browser=playwright.chromium().launch(new LaunchOptions().setHeadless(false).setSlowMo(200));
	 BrowserContext context = browser.newContext();  
	 Page page=context.newPage();
	 page.navigate("https://www.opencart.com/");
	 page.getByText("LOGIN").press("Tab");
	 
	 page.getByPlaceholder("Email").type("admin");
	 page.getByPlaceholder("Password").type("admin");
	 context.close();
	
}
}
