package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AboutPage {

    private WebDriver driver;

    public AboutPage(WebDriver driver) {
        this.driver = driver;
    }

    

    private By aboutMenu = By.xpath("//a[@href='/about']");

    private By pageTitle = By.xpath("//h1[text()='About Us']");

    private By storyTitle = By.xpath("//h2[contains(text(),'We Bake Happiness Everyday')]");

    private By yearsExperience = By.xpath("//h2[text()='10+']");

    private By happyCustomers = By.xpath("//h2[text()='5000+']");

    private By customDesigns = By.xpath("//h2[text()='150+']");

    private By freshIngredients = By.xpath("//h2[text()='100%']");

    private By servicesTitle = By.xpath("//h2[text()='What Makes Us Special']");

    private By fastDelivery = By.xpath("//h3[text()='Fast Delivery']");

    private By freshIngredientService = By.xpath("//h3[text()='Fresh Ingredients']");

    private By customCakes = By.xpath("//h3[text()='Custom Cakes']");

    

    public void clickAboutMenu() {
        driver.findElement(aboutMenu).click();
    }

    public String getPageTitle() {
        return driver.findElement(pageTitle).getText();
    }

    public String getStoryTitle() {
        return driver.findElement(storyTitle).getText();
    }

    public boolean isYearsExperienceDisplayed() {
        return driver.findElement(yearsExperience).isDisplayed();
    }

    public boolean isHappyCustomersDisplayed() {
        return driver.findElement(happyCustomers).isDisplayed();
    }

    public boolean isCustomDesignsDisplayed() {
        return driver.findElement(customDesigns).isDisplayed();
    }

    public boolean isFreshIngredientsDisplayed() {
        return driver.findElement(freshIngredients).isDisplayed();
    }

    public boolean isServicesTitleDisplayed() {
        return driver.findElement(servicesTitle).isDisplayed();
    }

    public boolean isFastDeliveryDisplayed() {
        return driver.findElement(fastDelivery).isDisplayed();
    }

    public boolean isFreshIngredientServiceDisplayed() {
        return driver.findElement(freshIngredientService).isDisplayed();
    }

    public boolean isCustomCakesDisplayed() {
        return driver.findElement(customCakes).isDisplayed();
    }
}