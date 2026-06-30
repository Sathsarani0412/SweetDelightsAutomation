package pages;

import java.util.ArrayList;
import org.openqa.selenium.Alert;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {

    private WebDriver driver;

    
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

   




	private By logo = By.cssSelector(".logo img");

    private By homeLink = By.linkText("Home");
    private By cakesLink = By.linkText("Cakes");
    private By aboutLink = By.linkText("About Us");
    private By customCakesLink = By.linkText("Custom Cakes");
    private By contactLink = By.linkText("Contact");

    private By searchBox = By.id("homeSearch");

    private By cartIcon = By.className("cart-icon");

    private By orderNowButton = By.className("order-btn");

    private By heroBanner = By.cssSelector(".hero img");

    private By featuredHeading = By.tagName("h2");

    private By viewAllCakesButton = By.className("view-btn");

    private By cakeCards = By.className("cake-card");

    private By footerSection = By.className("footer-features");


 private By Featuredtop = By.xpath("//div[@class='featured-top']//div");
 
  private By cakeNames = By.cssSelector(".cake-card h3");
  
  private By cakePrices = By.cssSelector(".cake-bottom p");
  
  private By addtoCart = By.xpath("//div[@class='cake-card']//button");
  
  private By cartCount = By.cssSelector(".cart-icon span");
  
  
  public String acceptAlert() {

	    Alert alert = driver.switchTo().alert();

	    String text = alert.getText();

	    alert.accept();

	    return text;
	}
  
  public boolean isAddtoCartButtonDisplayed() {
      return driver.findElement(addtoCart).isDisplayed();
  }
  
  public void clickFirstAddToCart() {
	    driver.findElements(addtoCart).get(0).click();
	}

	public String getCartCount() {
	    return driver.findElement(cartCount).getText();
	}

  
  private By cakedescriptions = By.cssSelector(".cake-card .description");
  public List<String>  getCakeDescriptions() {
	  List<WebElement>  elements = driver.findElements(cakedescriptions);
		 List <String> descriptions = new ArrayList<>();
		 for (WebElement e: elements) {
			 descriptions.add(e.getText());
		 }
		 return descriptions;
  }
  
  
 public List<String>  getCakeNames() {
	 List<WebElement>  elements = driver.findElements(cakeNames);
	 List <String> names = new ArrayList<>();
	 for (WebElement e: elements) {
		 names.add(e.getText());
	 }
	 return names;
 }
 
 public List<String> getCakePrices() {

	    List<WebElement> elements = driver.findElements(cakePrices);

	    List<String> prices = new ArrayList<>();

	    for(WebElement e : elements) {
	        prices.add(e.getText());
	    }

	    return prices;
	}
  
   public boolean isFeaturedTopDisplayed() {
	   return driver.findElement(Featuredtop).isDisplayed();
	   
   }
  
    public boolean isLogoDisplayed() {
        return driver.findElement(logo).isDisplayed();
    }

    public boolean isSearchBoxDisplayed() {
        return driver.findElement(searchBox).isDisplayed();
    }

    public boolean isOrderNowButtonDisplayed() {
        return driver.findElement(orderNowButton).isDisplayed();
    }

    public boolean isHeroBannerDisplayed() {
        return driver.findElement(heroBanner).isDisplayed();
    }

    public boolean isFooterDisplayed() {
        return driver.findElement(footerSection).isDisplayed();
    }

    public boolean isCartIconDisplayed() {
        return driver.findElement(cartIcon).isDisplayed();
    }

    

    public void clickHome() {
        driver.findElement(homeLink).click();
    }

    public void clickCakes() {
        driver.findElement(cakesLink).click();
    }

    public void clickAbout() {
        driver.findElement(aboutLink).click();
    }

    public void clickCustomCakes() {
        driver.findElement(customCakesLink).click();
    }

    public void clickContact() {
        driver.findElement(contactLink).click();
    }

    public void clickOrderNow() {
        driver.findElement(orderNowButton).click();
    }

    public void clickViewAllCakes() {
        driver.findElement(viewAllCakesButton).click();
    }

   

    public void searchCake(String cakeName) {

        driver.findElement(searchBox).clear();

        driver.findElement(searchBox).sendKeys(cakeName);

    }
    
  
    

    public int getCakeCardCount() {

        List<WebElement> cakes = driver.findElements(cakeCards);

        return cakes.size();

    }

    public String getPageTitle() {

        return driver.getTitle();

    }
    public String getSearchText() {
        return driver.findElement(searchBox).getAttribute("value");
    }
    
    public String getFeaturedTopText()
    {
    	return driver.findElement(Featuredtop).getText();
    }

}