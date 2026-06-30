package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;



public class customcakes {

    private WebDriver driver;

    public customcakes(WebDriver driver) {
        this.driver = driver;
    }

    private By address = By.cssSelector(".top-left span:first-child");
    private By phone = By.cssSelector(".top-left span:nth-child(2)");

    private By facebook = By.cssSelector(".fa-facebook-f");
    private By instagram = By.cssSelector(".fa-instagram");
    private By twitter = By.cssSelector(".fa-twitter");
    private By logo = By.cssSelector(".logo img");

    private By home = By.linkText("Home");
    private By cakes = By.linkText("Cakes");
    private By about = By.linkText("About Us");
    private By customCake = By.linkText("Custom Cakes");
    private By contact = By.linkText("Contact");

    private By cartCount = By.id("cartCount");

    private By orderNow = By.cssSelector(".order-btn");
    private By banner = By.cssSelector(".custom-banner img");
    private By steps = By.cssSelector(".step");

    private By activeStep = By.cssSelector(".step.active");
    private By step1 = By.id("stepPage1");
    private By step2 = By.id("stepPage2");
    private By step3 = By.id("stepPage3");
    private By step4 = By.id("stepPage4");
    private By step5 = By.id("stepPage5");
    private By flavourCards =By.cssSelector(".flavour-grid > .flavour-card");
    private By flavourImages = By.cssSelector(".flavour-grid > .flavour-card > img");
    private By flavourTitles =By.cssSelector(".flavour-card h3");
    private By sizeCards = By.xpath("//*[@id='stepPage2']//div[@class='options-grid'][1]//div");
    
    private By shapeCards = By.xpath("//*[@id='stepPage2']//div[@class='options-grid'][2]//div");
    private By themeCards =By.cssSelector("#stepPage3 .option-card");
    private By extras = By.cssSelector(".extras-list input");
    private By requestNote =By.id("requestNote");
    private By previous = By.xpath("//button[contains(@onclick,'prevStep')]");
    private By next = By.xpath("//button[contains(@onclick,'nextStep')]");
    private By previewImage =By.id("previewImage");
    private By flavourSummary =By.id("summaryFlavour");
    private By sizeSummary =By.id("summarySize");
    private By shapeSummary =By.id("summaryShape");
    private By themeSummary =By.id("summaryTheme");
    private By extrasSummary =By.id("summaryExtras");
    private By totalPrice =By.id("totalPrice");
    private By addCart =By.cssSelector(".cart-btn");
    private By requestQuote =By.cssSelector(".quote-btn");
    private By chatPopup =By.id("chatPopup");
    private By chatInput =By.id("chatInput");
    private By sendButton =By.xpath("//button[contains(@onclick,'sendMessage')]");
    private By features =By.cssSelector(".feature");
    private By summaryFlavour = By.id("summaryFlavour");
    private By summarySize = By.id("summarySize");
    private By summaryShape = By.id("summaryShape");
    private By summaryTheme = By.id("summaryTheme");
    private By summaryExtras = By.id("summaryExtras");
    
    
    
    
    
    public String getAddress(){
        return driver.findElement(address).getText();
    }

    public String getPhone(){
        return driver.findElement(phone).getText();
    }

    public boolean isFacebookDisplayed(){
        return driver.findElement(facebook).isDisplayed();
    }

    public boolean isInstagramDisplayed(){
        return driver.findElement(instagram).isDisplayed();
    }

    public boolean isTwitterDisplayed(){
        return driver.findElement(twitter).isDisplayed();
    }
    public boolean isLogoDisplayed(){
        return driver.findElement(logo).isDisplayed();
    }

    public void clickOrderNow(){
        driver.findElement(orderNow).click();
    }

    public String getCartCount(){
        return driver.findElement(cartCount).getText();
    }
    public boolean isBannerDisplayed(){
        return driver.findElement(banner).isDisplayed();
    }
    public int getStepCount(){

        return driver.findElements(steps).size();
    }

    public String getActiveStep(){

        return driver.findElement(activeStep).getText();
    }
    public int getFlavourCount(){

        return driver.findElements(flavourCards).size();
    }

    public int getFlavourImageCount(){

        return driver.findElements(flavourImages).size();
    }

    public List<String> getFlavours(){

        List<String> list=new ArrayList<>();

        for(WebElement e:driver.findElements(flavourTitles)){

            list.add(e.getText());
        }

        return list;
    }
    public void selectChocolate(){

        driver.findElements(flavourCards).get(0).click();
    }

    public void selectVanilla(){

        driver.findElements(flavourCards).get(1).click();
    }

    public void selectRedVelvet(){

        driver.findElements(flavourCards).get(2).click();
    }
    public List<String> getSizes(){

        List<String> list=new ArrayList<>();

        for(WebElement e:driver.findElements(sizeCards)){

            list.add(e.getText());
        }

        return list;
    }

    public void selectSize(int index){

        driver.findElements(sizeCards).get(index).click();
    }
    public void selectShape(int index){

        driver.findElements(shapeCards).get(index).click();
    }
    public int getThemeCount(){

        return driver.findElements(themeCards).size();
    }

    public void selectTheme(int index){

        driver.findElements(themeCards).get(index).click();
    }
    public int getExtrasCount(){

        return driver.findElements(extras).size();
    }

    public void selectExtra(int index){

        driver.findElements(extras).get(index).click();
    }
    public void enterNote(String note){

        driver.findElement(requestNote).sendKeys(note);
   
    }
    public void clickNext(){

        driver.findElement(next).click();
    }

    public void clickPrevious(){

        driver.findElement(previous).click();
    }
    
    public String getSummaryFlavour(){

        return driver.findElement(flavourSummary).getText();
    }

    public String getPrice(){

        return driver.findElement(totalPrice).getText();
    }
    public void clickAddToCart(){

        driver.findElement(addCart).click();
    }

    public void clickRequestQuote(){

        driver.findElement(requestQuote).click();
    }
    public boolean isChatVisible(){

        return driver.findElement(chatPopup).isDisplayed();
    }

    public void sendMessage(String msg){

        driver.findElement(chatInput).sendKeys(msg);

        driver.findElement(sendButton).click();
    }
    public int getFeatureCount(){

        return driver.findElements(features).size();
    }
   

    public String getSummarySize() {

        return driver.findElement(summarySize).getText();
    }

    public String getSummaryShape() {

        return driver.findElement(summaryShape).getText();
    }

    public String getSummaryTheme() {

        return driver.findElement(summaryTheme).getText();
    }

    public String getSummaryExtras() {

        return driver.findElement(summaryExtras).getText();
    }
}