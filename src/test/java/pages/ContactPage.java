package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContactPage {

    private WebDriver driver;

    public ContactPage(WebDriver driver) {
        this.driver = driver;
    }

   

    private By logo = By.xpath("//div[@class='logo']/img");

    private By homeMenu = By.xpath("//a[@href='/']");

    private By cakesMenu = By.xpath("//a[@href='/cakes']");

    private By customCakesMenu = By.xpath("//a[@href='/custom-cakes']");

    private By aboutMenu = By.xpath("//a[@href='/about']");

    private By contactMenu = By.xpath("//a[@href='/contact']");

    private By activeContactMenu = By.xpath("//a[@href='/contact' and contains(@class,'active')]");

    private By cartIcon = By.cssSelector(".cart-icon");

    private By cartCount = By.cssSelector(".cart-icon span");

    private By orderNowButton = By.cssSelector(".order-btn");

  

    private By contactBanner = By.cssSelector(".contact-banner");

    private By bannerTitle = By.xpath("//section[@class='contact-banner']//h1");

    private By breadcrumb = By.xpath("//section[@class='contact-banner']//p");

    private By bannerImage = By.xpath("//section[@class='contact-banner']//img");

   

    private By getInTouchLabel = By.xpath("//span[text()='GET IN TOUCH']");

    private By contactHeading =
            By.xpath("//h2[contains(text(),'We') and contains(text(),'Love')]");

    private By description =
            By.xpath("//div[@class='contact-info']/p");

   

    private By locationTitle =
            By.xpath("//h4[text()='Our Location']");

    private By locationText =
            By.xpath("//h4[text()='Our Location']/following-sibling::p");

   

    private By phoneTitle =
            By.xpath("//h4[text()='Phone Number']");

    private By phoneNumber =
            By.xpath("//h4[text()='Phone Number']/following-sibling::p");

   

    private By emailTitle =
            By.xpath("//h4[text()='Email Address']");

    private By emailAddress =
            By.xpath("//h4[text()='Email Address']/following-sibling::p");


    private By openingHoursTitle =
            By.xpath("//h4[text()='Opening Hours']");

    private By openingHours =
            By.xpath("//h4[text()='Opening Hours']/following-sibling::p");

   
    private By formTitle =
            By.xpath("//h3[text()='Send Message']");

    private By nameField =
            By.xpath("//input[@placeholder='Your Name']");

    private By emailField =
            By.xpath("//input[@placeholder='Your Email']");

    private By phoneField =
            By.xpath("//input[@placeholder='Phone Number']");

    private By subjectField =
            By.xpath("//input[@placeholder='Subject']");

    private By messageField =
            By.xpath("//textarea[@placeholder='Write Your Message']");

    private By sendMessageButton =
            By.xpath("//button[@type='submit']");

   
    private By mapSection =
            By.cssSelector(".map-section");

    private By googleMap =
            By.cssSelector(".map-section iframe");

   
    private By footer =
            By.tagName("footer");

    private By freeDelivery =
            By.xpath("//h4[text()='Free Delivery']");

    private By freshlyBaked =
            By.xpath("//h4[text()='Freshly Baked']");

    private By qualityIngredients =
            By.xpath("//h4[text()='Quality Ingredients']");

    private By support247 =
            By.xpath("//h4[text()='24/7 Support']");
    private By infoBoxes =
            By.cssSelector(".info-box");

    private By locationIcon =
            By.xpath("//h4[text()='Our Location']/../../i");

    private By phoneIcon =
            By.xpath("//h4[text()='Phone Number']/../../i");

    private By emailIcon =
            By.xpath("//h4[text()='Email Address']/../../i");

    private By clockIcon =
            By.xpath("//h4[text()='Opening Hours']/../../i");

    

   
   

    public void clickHomeMenu() {
        driver.findElement(homeMenu).click();
    }

    public void clickCakesMenu() {
        driver.findElement(cakesMenu).click();
    }

    public void clickCustomCakesMenu() {
        driver.findElement(customCakesMenu).click();
    }

    public void clickAboutMenu() {
        driver.findElement(aboutMenu).click();
    }

    public void clickContactMenu() {
        driver.findElement(contactMenu).click();
    }

    public void clickOrderNow() {
        driver.findElement(orderNowButton).click();
    }

 

    public String getBannerTitle() {
        return driver.findElement(bannerTitle).getText();
    }

    public String getBreadcrumb() {
        return driver.findElement(breadcrumb).getText();
    }

    public String getContactHeading() {
        return driver.findElement(contactHeading).getText();
    }

    public String getDescription() {
        return driver.findElement(description).getText();
    }

    public String getLocation() {
        return driver.findElement(locationText).getText();
    }

    public String getPhoneNumber() {
        return driver.findElement(phoneNumber).getText();
    }

    public String getEmailAddress() {
        return driver.findElement(emailAddress).getText();
    }

    public String getOpeningHours() {
        return driver.findElement(openingHours).getText();
    }

    public String getCartCount() {
        return driver.findElement(cartCount).getText();
    }

   
    public void enterName(String name) {
        driver.findElement(nameField).clear();
        driver.findElement(nameField).sendKeys(name);
    }

    public void enterEmail(String email) {
        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(email);
    }

    public void enterPhone(String phone) {
        driver.findElement(phoneField).clear();
        driver.findElement(phoneField).sendKeys(phone);
    }

    public void enterSubject(String subject) {
        driver.findElement(subjectField).clear();
        driver.findElement(subjectField).sendKeys(subject);
    }

    public void enterMessage(String message) {
        driver.findElement(messageField).clear();
        driver.findElement(messageField).sendKeys(message);
    }

    public void clickSendMessage() {
        driver.findElement(sendMessageButton).click();
    }

    public void fillContactForm(String name,
                                String email,
                                String phone,
                                String subject,
                                String message) {

        enterName(name);
        enterEmail(email);
        enterPhone(phone);
        enterSubject(subject);
        enterMessage(message);
    }

 

    public boolean isLogoDisplayed() {
        return driver.findElement(logo).isDisplayed();
    }

    public boolean isCartDisplayed() {
        return driver.findElement(cartIcon).isDisplayed();
    }

    public boolean isOrderButtonDisplayed() {
        return driver.findElement(orderNowButton).isDisplayed();
    }

    public boolean isBannerDisplayed() {
        return driver.findElement(contactBanner).isDisplayed();
    }

    public boolean isBannerImageDisplayed() {
        return driver.findElement(bannerImage).isDisplayed();
    }

    public boolean isGetInTouchDisplayed() {
        return driver.findElement(getInTouchLabel).isDisplayed();
    }

    public boolean isContactHeadingDisplayed() {
        return driver.findElement(contactHeading).isDisplayed();
    }

    public boolean isLocationDisplayed() {
        return driver.findElement(locationTitle).isDisplayed();
    }

    public boolean isPhoneDisplayed() {
        return driver.findElement(phoneTitle).isDisplayed();
    }

    public boolean isEmailDisplayed() {
        return driver.findElement(emailTitle).isDisplayed();
    }

    public boolean isOpeningHoursDisplayed() {
        return driver.findElement(openingHoursTitle).isDisplayed();
    }

    public boolean isFormDisplayed() {
        return driver.findElement(formTitle).isDisplayed();
    }

    public boolean isNameFieldDisplayed() {
        return driver.findElement(nameField).isDisplayed();
    }

    public boolean isEmailFieldDisplayed() {
        return driver.findElement(emailField).isDisplayed();
    }

    public boolean isPhoneFieldDisplayed() {
        return driver.findElement(phoneField).isDisplayed();
    }

    public boolean isSubjectFieldDisplayed() {
        return driver.findElement(subjectField).isDisplayed();
    }

    public boolean isMessageFieldDisplayed() {
        return driver.findElement(messageField).isDisplayed();
    }

    public boolean isSendButtonDisplayed() {
        return driver.findElement(sendMessageButton).isDisplayed();
    }

    public boolean isGoogleMapDisplayed() {
        return driver.findElement(googleMap).isDisplayed();
    }

    public boolean isFooterDisplayed() {
        return driver.findElement(footer).isDisplayed();
    }

    public boolean isFreeDeliveryDisplayed() {
        return driver.findElement(freeDelivery).isDisplayed();
    }

    public boolean isFreshlyBakedDisplayed() {
        return driver.findElement(freshlyBaked).isDisplayed();
    }

    public boolean isQualityIngredientsDisplayed() {
        return driver.findElement(qualityIngredients).isDisplayed();
    }

    public boolean isSupportDisplayed() {
        return driver.findElement(support247).isDisplayed();
    }

    public boolean isLocationIconDisplayed() {
        return driver.findElement(locationIcon).isDisplayed();
    }

    public boolean isPhoneIconDisplayed() {
        return driver.findElement(phoneIcon).isDisplayed();
    }

    public boolean isEmailIconDisplayed() {
        return driver.findElement(emailIcon).isDisplayed();
    }

    public boolean isClockIconDisplayed() {
        return driver.findElement(clockIcon).isDisplayed();
    }

    public boolean isContactMenuActive() {
        return driver.findElement(activeContactMenu).isDisplayed();
    }

    public int getInfoBoxCount() {
        return driver.findElements(infoBoxes).size();
    } 
    

}