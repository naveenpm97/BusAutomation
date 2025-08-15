package element_Repository;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	public HomePage(WebDriver driver) {
	PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath ="//button[text()='Today']")
	private WebElement todayBt;

	@FindBy(xpath ="//button[text()='Tomorrow']")
	private WebElement tomorrowBt;
	
	@FindBy(xpath ="//div[text()='From']")
	private WebElement fromTx;
	
	@FindBy(xpath = "//div[text()='To']")
	private WebElement ToTx;
	
	@FindBy(xpath = "//button[text()='Search buses']")
	private WebElement searchBt;
	
	@FindBy(xpath ="//div[text()='Account']")
	private WebElement AccountBt;
	
	@FindBy(xpath ="//div[text()='Bookings']" )
	private WebElement BookingBt;
	
	@FindBy(xpath ="//i[@class='icon___9beafd icon icon-date_range']")
	private WebElement dateIcon;

	/**
	 * @return the todayBt
	 */
	public WebElement getTodayBt() {
		return todayBt;
	}

	/**
	 * @return the tomorrowBt
	 */
	public WebElement getTomorrowBt() {
		return tomorrowBt;
	}

	/**
	 * @return the fromTx
	 */
	public WebElement getFromTx() {
		return fromTx;
	}

	/**
	 * @return the toTx
	 */
	public WebElement getToTx() {
		return ToTx;
	}

	/**
	 * @return the searchBt
	 */
	public WebElement getSearchBt() {
		return searchBt;
	}

	/**
	 * @return the accountBt
	 */
	public WebElement getAccountBt() {
		return AccountBt;
	}

	/**
	 * @return the bookingBt
	 */
	public WebElement getBookingBt() {
		return BookingBt;
	}
	
	
	
}
