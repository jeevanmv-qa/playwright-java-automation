package day1;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page.GetByRoleOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.options.AriaRole;

public class Assertmethods {
	/*assertThat(page).hasTitle();
	 *assertThat(locator).has
	 * 
	 */
public static void main(String[] args) {
	Playwright playwright = Playwright.create();
	Browser launch = playwright.chromium().launch(new LaunchOptions().setHeadless(false).setSlowMo(60));
	Page page = launch.newPage();

	page.navigate("https://www.facebook.com/");
	page.locator("input[name='email']").type("jeevanmvmadeike@gmail.com");
	page.locator("input[name='pass']").type("jeevan1232");
	assertThat(page).hasTitle("Facebook");
	assertThat(page.getByRole(AriaRole.HEADING, new GetByRoleOptions().setName("Log in to Facebook"))).isVisible();
	Locator logIn=page.getByRole(AriaRole.BUTTON,new GetByRoleOptions().setName("log in"));
	assertThat(logIn).hasAttribute("href","");
	
	
}
}
