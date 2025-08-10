package PageObejct;

import java.time.format.DateTimeFormatter;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

public class InitialPage {

	public static Page page;
    public static Playwright pw;
    public static Browser bw;

	
    private final Locator fromInput;
    private final Locator toInput;
    private final Locator FareRadio;
    private final Locator oneWayRadio;
    private final Locator departDateField;
    private final Locator searchButton;
    private final Locator cookiesButton;
    private final DateTimeFormatter pickerFormatter = DateTimeFormatter.ofPattern("dd MMMM yyyy");
 
	   public InitialPage(Page page) {
		   this.page = page;
	        this.fromInput = page.locator("input#from");
	        this.toInput = page.locator("input#to");
	        this.FareRadio= page.locator("#fare");
	        this.oneWayRadio = page.locator("(//option[@value='oneWay'])[1]");
	        this.departDateField = page.locator("input#departureDate");
	        this.searchButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Find flights"));
	        		//page.locator("button#flight-search-tab-inputs-flights-button-find-flights");
	        this.cookiesButton=page.locator("button[id='ensAcceptAll']");
	        
	}
	   
	   public void try1() {
		   
		page.selectOption("select#fare", "oneWay");
	   }
   
	   public void enterfareTrip() {
		  FareRadio.click();
	        oneWayRadio.click();
	   }
	    
	   public void enterFlightDetails(String from, String to, String departDate) {
		  fromInput.fill(from);
	        page.keyboard().press("Enter");

	        toInput.fill(to);
	        page.keyboard().press("Enter");
             
	        departDateField.click();
	       
	        page.evaluate("document.querySelector('input#departureDate').focus()");
	        departDateField.fill(departDate);
//	        departDateField.press("Enter");
//	        departDateField.press("Tab");
//	      
	       // page.keyboard().press("Enter");// e.g., "22/06/2025"
	    }
	   
	   
	   public void try2() {
		   page.selectOption("select#travelClass", "First");	
		   }
	   
	   public void cookies() {
		   cookiesButton.click();
	      
	    }
	    
	   
	   public void clickFindFlights() {
	        searchButton.click();
	      
	    }
	    
	   
	   
}
