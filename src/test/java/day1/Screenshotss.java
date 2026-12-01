package day1;

import java.nio.file.Paths;
import java.util.Arrays;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Page.ScreenshotOptions;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.ScreenshotCaret;

public class Screenshotss {
public static void main(String[] args) {
	Playwright playwright = Playwright.create();
	Browser browser = playwright.chromium().launch(new LaunchOptions().setHeadless(false));
	Page page = browser.newPage();
	page.navigate("https://facebook.com");
	page.locator(".input");
	//page level ScreenShot
	page.screenshot(new ScreenshotOptions().setPath(Paths.get("/PlayAuto/target")));
	//full page ScreenShot
    page.screenshot(new ScreenshotOptions().setFullPage(true).setPath(Paths.get("./snap/fullpage.png")));
    //locator Screenshot
    Locator message = page.locator("#message");
    message.screenshot(new Locator.ScreenshotOptions().setPath(Paths.get(".snap/message.jpg")));
    //masking the locator
    Locator input  = page.locator("input#user-message");
    input.type("something ");
    input.scrollIntoViewIfNeeded();
    page.screenshot(new ScreenshotOptions().setPath(Paths.get("./snap/input.png")).setMask(Arrays.asList(input)));
    //hide the caret 
    input.click();
    page.screenshot(new ScreenshotOptions().setCaret(ScreenshotCaret.HIDE).setPath(Paths.get("./snap/caretHide.png")));
	
	
}
}
