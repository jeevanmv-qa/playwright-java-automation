package day4;

import java.util.List;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Frame;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Frames {
public static void main(String[] args) {
	Playwright playwright = Playwright.create();
	BrowserType chromium = playwright.chromium();
	Browser browser = chromium.launch(new LaunchOptions().setHeadless(false));
	Page page = browser.newPage();
	page.navigate("google.com");
	
	 //get all the frames in the page 
	  List<Frame> frames=page.frames();
	  System.out.println(frames.size());
	  
	  //get url of  all frames
	  frames.forEach(frame->System.out.println(frame.url()));
	  
	  //Handling nested  frames 
	FrameLocator firstFrame = page.frameLocator("#first");
	firstFrame.getByPlaceholder("Enter name").type("jeevan");
	FrameLocator nesterFrame = firstFrame.frameLocator("iframe.has-background");
	nesterFrame.getByPlaceholder("enter the email").type("jeevan@gmail.com");
	firstFrame.getByPlaceholder("Enter name").type("chethan");
}
}
