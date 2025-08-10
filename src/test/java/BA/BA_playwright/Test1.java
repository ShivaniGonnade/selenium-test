package BA.BA_playwright;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;
public class Test1 {
	  public static void main(String[] args) throws Exception {
	    try (Playwright pw = Playwright.create()) {
	      Browser browser = pw.chromium()
	                          .launch(new BrowserType.LaunchOptions().setHeadless(false));
	      Page page = browser.newPage();
	      page.navigate("https://www.britishairways.com/");
	      
	      BrowserContext context = browser.newContext(new Browser.NewContextOptions()
	    	        .setStorageState(null)  // Start with no cookies or localStorage
	    	      );
	      page.waitForLoadState(LoadState.NETWORKIDLE);
	      Thread.sleep(5000);
	      
	    page.click("//button[id='ensAcceptAll']");
	      // Wait for the dropdown toggle to appear
	      page.waitForSelector("css=[data-test='trip-type-dropdown']");  // update selector if needed

	      // Click to open the fare selection dropdown menu
	      page.click("css=[data-test='trip-type-dropdown']");

	      // Click the "One‑way" option (adjust visible text/selector accordingly)
	      page.click("text=One‑way");

	      // You can assert or continue after the selection
	      page.waitForTimeout(1000);
	      
	      System.out.println("✅ One-way option selected");
	    }
	  }
	}


