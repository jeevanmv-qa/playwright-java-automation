package day1;

import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Browser.NewContextOptions;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RecordVideoSize;

public class RecordVideo {
	public static void main(String[] args) {
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new LaunchOptions().setHeadless(false));
		BrowserContext context = browser.newContext(new  NewContextOptions().setRecordVideoDir(Paths.get("video"))
				.setRecordVideoSize(new RecordVideoSize(1280, 720)));
		Page page = context.newPage();
		page.navigate("google.com");
		page.locator(".name");
		context.close();
		browser.close();
		playwright.close();
	}
}
