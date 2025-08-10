package BA.BA_playwright;


import org.junit.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import com.microsoft.playwright.*;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

//@UsePlaywright
public class ASimplePlaywrightTest {
	Playwright playwright;
	Browser browser;
	Page page;
	
	@BeforeEach
	void setup() {
		 playwright = Playwright.create();
	     browser = playwright.chromium().launch();
		 page = browser.newPage();
	}
	
	@AfterEach
	void teardown() {
		browser.close();
		playwright.close();
	}
	

	@Test
	public void ShouldShowThePageTiTle() {
		
		page.navigate("https://practicesoftwaretesting.com/");
		String title = page.title();
		
		Assertions.assertTrue(title.contains("Practice Software Testing"));
		
		
	}
	
	@Test
	public void ShouldSearchByKeyword() {
		
		page.navigate("https://practicesoftwaretesting.com/");
		page.locator("//input[@id='search-query']").fill("Pliers");
		page.locator("//button[normalize-space()='Search']").click();
		int MatchingSearcResults = page.locator(".card").count();
		
		Assertions.assertTrue(MatchingSearcResults > 0);
		
	
	}
}
