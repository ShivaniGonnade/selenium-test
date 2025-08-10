package StepDefination;

import com.microsoft.playwright.Browser;


import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Page.ScreenshotOptions;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.LoadState;

import PageObejct.InitialPage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;

import static org.junit.Assert.assertEquals;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;

public class StepDef {
	private Playwright playwright;
    private Browser browser;
    private Page page;
    public InitialPage init;
    
    @Before
    public void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
        init = new InitialPage(page);
    }
     
     @Given("user navigate to British Airways website")
     public void user_navigate_to_british_airways_website() {
         page.navigate("https://www.britishairways.com");
    	 page.waitForLoadState(LoadState.NETWORKIDLE);
    	 
     }

     @When("user enter the details")
     public void user_enter_the_details() throws Exception {
    	 
    	 init.cookies();
    	 Thread.sleep(3000);
    	 init.try1();
    	 //init.enterfareTrip();
    	 init.enterFlightDetails("London Heathrow (LHR)", "New York John F Kennedy (JFK)", "22/10/2025");
    	 Thread.sleep(5000);
    	// page.evaluate("document.getElementById('input#departureDate').value='22/10/2025'");
    	 init.try2();
        
     }

     @When("click on find flight button")
     public void click_on_find_flight_button() throws Exception {
    	 init.clickFindFlights();
    	 page.waitForLoadState(LoadState.NETWORKIDLE);
    	 
     }

     @Then("user will get navigates to pagetitle {string}")
     public void user_will_get_navigates_to_pagetitle(String expectedTitle) throws Exception {
          page.waitForLoadState();
          Thread.sleep(3000);
         String actualTitle = page.title();
         System.out.println(actualTitle);
         assertEquals(expectedTitle, actualTitle);
         page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("Screenshot.png")).setFullPage(true));
     }
     
     @AfterMethod
     public void Aftermethod(ITestResult result) throws IOException {
    	 if(ITestResult.FAILURE==result.getStatus()) {
    		 Path dir = Paths.get("target", "screenshots");
    		    Files.createDirectories(dir);

    		    Path shot = dir.resolve(result.getName() + "-" + System.currentTimeMillis() + ".png");
    		    page.waitForLoadState();  // ensure ready
    		    page.screenshot(new Page.ScreenshotOptions()
    		      .setPath(shot)
    		      .setFullPage(true));

    		    System.out.println("Saved screenshot to: " + shot.toAbsolutePath());
    		 }
    	 }
	
     
     @After
     public void tearDown() {
         browser.close();
         playwright.close();
     }
     
    
}
