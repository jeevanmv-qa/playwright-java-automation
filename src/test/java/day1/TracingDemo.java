package day1;

import java.nio.file.Path;
import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Tracing;

public class TracingDemo {
 public static void main(String[] args) {
	Playwright playwright = Playwright.create();
	Browser browser = playwright.chromium().launch();
	BrowserContext context = browser.newContext();
	context.tracing().start(new Tracing.StartOptions().setScreenshots(true).setScreenshots(true).setSources(true));
	Page page = context.newPage();
	page.navigate("https://www.facebook.com");
	
	context.tracing().stop(new Tracing.StopOptions().setPath(Paths.get("traces.zip")));
}
}
