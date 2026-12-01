package day4;

import java.util.List;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class HandleMultiWindows {
 public static void main(String[] args) {
	Playwright playwright = Playwright.create();
	Browser browser = playwright.chromium().launch(new LaunchOptions().setHeadless(false));
	Page page = browser.newPage();
	page.navigate("facebook.com");
	Page tabs= page.waitForPopup( new Page.WaitForPopupOptions().setPredicate(p->p.context().pages().size()==3),
			()->{
	        page.getByText("follow all").click(); //this line  is enough if its single  window 
	});
  
	//to  switch between the windows 
	List<Page> list = tabs.context().pages();
	System.out.println(list.size());
	list.forEach(tab->{tab.waitForLoadState();
		         System.out.println(tab.title());
	});
	page.context().newPage();//this is for new tab in same browser session 
}
}
