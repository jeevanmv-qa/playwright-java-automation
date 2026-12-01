package day4;

import java.util.List;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.SelectOption;

public class DropDown {
	public static void main(String[] args) {
		Browser browser = Playwright.create().chromium().launch(new LaunchOptions().setHeadless(false));
		Page page = browser.newPage();
		page.navigate("https://google.com");
		 Locator drop=page.locator(".message");
		 //select by value		 
		 drop.selectOption("java");
		 //select by text or label
		 drop.selectOption(new SelectOption().setLabel("python"));
		 //select by  Index
		 drop.selectOption(new SelectOption().setIndex(2));
		 
		 //select my multiDropDown
		 drop.selectOption(new String[] {"c", "c++"});
		 
		 //get all the option in the drop-down 
		 Locator options = drop.locator("option");
		 List<String> allTexts = options.allInnerTexts();
		 allTexts.forEach(option->System.out.println(option));
		 System.out.println(options.count());
		 
		 
		 //Select Jquerry 
		 Locator country=page.locator("span").first(); //first() methods returns first locator in the List 
		  country.click();
		  Locator list=page.locator("span.select-result ul li",new Page.LocatorOptions().setHasText("india")); //locator chaining concept 
		  list.click();

	}

}
