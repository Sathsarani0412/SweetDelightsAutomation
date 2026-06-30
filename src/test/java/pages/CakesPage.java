package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;



public class CakesPage {

    private WebDriver driver;

    public CakesPage(WebDriver driver) {
        this.driver = driver;
    }



	private By topHeader = By.className("top-header");
    private By address = By.xpath("//div[@class='top-left']/span[1]");
    private By phoneNumber = By.xpath("/html/body/div/div[1]/span[2]");



    private By logo = By.cssSelector(".logo img");

    private By homeLink = By.linkText("Home");
    private By cakesLink = By.linkText("Cakes");
    private By aboutLink = By.linkText("About Us");
    private By customCakesLink = By.linkText("Custom Cakes");
    private By contactLink = By.linkText("Contact");

    

    private By navbarSearchBox = By.id("searchInput");

   

    private By cartIcon = By.className("cart-icon");
    private By cartCount = By.id("cartCount");

   

    private By orderNowButton = By.className("order-btn");

  

    private By bannerImage = By.cssSelector(".cake-banner img");

   

    private By sidebar = By.className("sidebar");

    private By searchHeading =
            By.xpath("//div[@class='sidebar']/h3");

    private By sidebarSearchBox = By.id("sidebarSearch");

    private By categoryHeading =
            By.xpath("(//h3[text()='Categories'])[1]");

    private By categoryList = By.xpath("//h3[text()='Categories']/following-sibling::ul/li");
            
    private By occasionHeading =
            By.xpath("(//h3[text()='Occasion'])[1]");

    private By occasionCheckboxes =
            By.cssSelector(".check input");

    private By occasionLabels =
            By.cssSelector(".check");

   
    private By cakesTopText =
            By.cssSelector(".cakes-top p");

    private By sortButton =
            By.cssSelector(".cakes-top button");

    

    private By cakeCards =
            By.className("cake-card");
    
    private By cakeImages =
            By.cssSelector(".cake-card img");

    private By cakeNames =
            By.cssSelector(".cake-card h3");

    private By cakeDescriptions =
            By.cssSelector(".cake-card .description");

    private By cakePrices =
            By.cssSelector(".cake-card .price");

    private By addToCartButtons =
            By.cssSelector(".cake-card button");
    
    public boolean isTopHeaderDisplayed() {
        return driver.findElement(topHeader).isDisplayed();
    }

    public boolean isLogoDisplayed() {
        return driver.findElement(logo).isDisplayed();
    }

    public boolean isNavbarSearchDisplayed() {
        return driver.findElement(navbarSearchBox).isDisplayed();
    }

    public boolean isCartIconDisplayed() {
        return driver.findElement(cartIcon).isDisplayed();
    }

    public boolean isOrderNowButtonDisplayed() {
        return driver.findElement(orderNowButton).isDisplayed();
    }

    public boolean isBannerDisplayed() {
        return driver.findElement(bannerImage).isDisplayed();
    }

    public boolean isSidebarDisplayed() {
        return driver.findElement(sidebar).isDisplayed();
    }

    public boolean isSidebarSearchDisplayed() {
        return driver.findElement(sidebarSearchBox).isDisplayed();
    }

    public boolean isSortButtonDisplayed() {
        return driver.findElement(sortButton).isDisplayed();
    }

    public boolean areCakeCardsDisplayed() {
        return driver.findElement(cakeCards).isDisplayed();
    }
    
    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getAddress() {
        return driver.findElement(address).getText();
    }

    public String getPhoneNumber() {
        return driver.findElement(phoneNumber).getText();
    }

    public String getSearchHeading() {
        return driver.findElement(searchHeading).getText();
    }

    public String getCategoryHeading() {
        return driver.findElement(categoryHeading).getText();
    }

    public String getOccasionHeading() {
        return driver.findElement(occasionHeading).getText();
    }

    public String getCakesTopText() {
        return driver.findElement(cakesTopText).getText();
    }

    public String getCartCount() {
        return driver.findElement(cartCount).getText();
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
    public void searchFromNavbar(String cakeName) {

        driver.findElement(navbarSearchBox).clear();

        driver.findElement(navbarSearchBox).sendKeys(cakeName);

    }
    public void searchFromSidebar(String cakeName) {

        driver.findElement(sidebarSearchBox).clear();

        driver.findElement(sidebarSearchBox).sendKeys(cakeName);

    }
    public int getCakeCardCount() {

        return driver.findElements(cakeCards).size();

    }
    
    public List<String> getCakeNames() {

        List<String> names = new ArrayList<>();

        List<WebElement> elements = driver.findElements(cakeNames);

        for(WebElement element : elements) {

            names.add(element.getText());

        }

        return names;

    }
    public List<String> getCakeDescriptions() {

        List<String> descriptions = new ArrayList<>();

        List<WebElement> elements = driver.findElements(cakeDescriptions);

        for(WebElement element : elements) {

            descriptions.add(element.getText());

        }

        return descriptions;

    }
    public List<String> getCakePrices() {

        List<String> prices = new ArrayList<>();

        List<WebElement> elements = driver.findElements(cakePrices);

        for(WebElement element : elements) {

            prices.add(element.getText());

        }

        return prices;

    }
    public int getCakeImageCount() {

        return driver.findElements(cakeImages).size();

    }
    public List<String> getCategories() {

        List<String> categories = new ArrayList<>();

        List<WebElement> elements = driver.findElements(categoryList);

        for(WebElement element : elements) {

        	  String text = element.getText().replaceAll("\\d+", "").trim();

              categories.add(text);
        }

        return categories;

    }
    public List<String> getOccasionLabels() {

        List<String> occasions = new ArrayList<>();

        List<WebElement> elements = driver.findElements(occasionLabels);

        for(WebElement element : elements) {

            occasions.add(element.getText());

        }

        return occasions;

    }
    public int getCheckboxCount() {

        return driver.findElements(occasionCheckboxes).size();

    }
    public void clickFirstAddToCart() {

        driver.findElements(addToCartButtons).get(0).click();

    }
    public void clickAddToCart(int index) {

        driver.findElements(addToCartButtons).get(index).click();

    }
    public String acceptAlert() {

        Alert alert = driver.switchTo().alert();

        String text = alert.getText();

        alert.accept();

        return text;

    }
    

}