package day1;

import  com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Page.GetByRoleOptions;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

public class LaunchBroweser {
	public static void main(String[] args) throws InterruptedException {
		Playwright playwright = Playwright.create();
		Browser  browser = playwright.chromium().launch(new LaunchOptions().setHeadless(false).setSlowMo(300));
		 Page page = browser.newPage();
//		 newPage.navigate("https://www.facebook.com/");
//		 newPage.locator("input[name='email']").type("jeevanmv@12332gmail.com");
//		 newPage.locator("input[name='pass']").type("jeevan@123");
//		 playwright.close();
//		 browser.close();
//		 Page  page=Playwright.create().chromium().launch(new LaunchOptions().setHeadless(false)).newContext().newPage();
		page.navigate("https://www.facebook.com/");
		page.locator("input[name='email']").pressSequentially("madikesahalli@gmail.com");
		page.locator("input[name='pass']").type("jeevan1232");
		assertThat(page).hasTitle("Facebook");
		page.getByRole(AriaRole.BUTTON,new GetByRoleOptions().setName("log in")).focus();
		Thread.sleep(3000);
	
		page.close();
		browser.close();
		playwright.close();			
	}	
}
