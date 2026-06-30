package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.time.Duration;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class OrderPage {

    WebDriver driver;
    private WebDriverWait wait;


    public OrderPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }
   

    

    private By fullName = By.id("name");
    private By phone = By.id("phone");
    private By email = By.id("email");
    private By deliveryDate = By.id("date");
    private By address = By.id("address");

    private By proceedPaymentBtn = By.xpath("//button[contains(text(),'Proceed To Payment')]");

   

    private By cardPaymentBtn = By.xpath("//button[@onclick='showCardPayment()']");
    private By cashOnDeliveryBtn =  By.xpath("//button[@onclick='cashOnDelivery()']");

    private By cardHolderName = By.id("cardName");
    private By cardNumber = By.id("cardNumber");
    private By expiry = By.id("expiry");
    private By cvv = By.id("cvv");

    private By payBtn = By.xpath("//button[@onclick='payNow()']");

   

    private By paymentMethod = By.id("paymentMethod");
    private By reviewTotal = By.id("reviewTotal");
    private By reviewItems = By.cssSelector(".review-item");

    private By confirmOrderBtn = By.xpath("//button[@onclick='confirmOrder()']");

   

    private By confirmMessage = By.xpath("//h2[text()='Order Confirmed!']");

   

    private By cartItems = By.cssSelector(".order-item");
    private By itemImages = By.cssSelector(".order-item img");
    private By increaseButtons = By.xpath("//button[text()='+']");
    private By decreaseButtons = By.xpath("//button[text()='-']");
    private By removeButtons = By.cssSelector(".remove-btn");

    private By subtotal = By.id("subtotal");
    private By grandTotal = By.id("grandTotal");

    

    private By searchBox = By.id("searchInput");
    private By searchResults = By.cssSelector(".search-item");

 

    private By activeSteps = By.cssSelector(".step.active");

    

    public void enterName(String name) {
        driver.findElement(fullName).sendKeys(name);
    }

    public void enterPhone(String number) {
        driver.findElement(phone).sendKeys(number);
    }

    public void enterEmail(String mail) {
        driver.findElement(email).sendKeys(mail);
    }

    public void enterDeliveryDate(String date) {
        driver.findElement(deliveryDate).sendKeys(date);
    }

    public void enterAddress(String add) {
        driver.findElement(address).sendKeys(add);
    }

    public void clickProceedToPayment() {

        driver.findElement(proceedPaymentBtn).click();

        try {

            Alert alert = wait.until(ExpectedConditions.alertIsPresent());

            System.out.println("ALERT = " + alert.getText());

            alert.accept();

            return;

        } catch (Exception e) {

        }

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("paymentPage")));
    } 


    public void clickCardPayment() {

        wait.until(ExpectedConditions.elementToBeClickable(cardPaymentBtn));

        driver.findElement(cardPaymentBtn).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("cardPaymentBox")));
    }

    public void clickCashOnDelivery() {

        wait.until(ExpectedConditions.elementToBeClickable(cashOnDeliveryBtn));

        driver.findElement(cashOnDeliveryBtn).click();

        try {

            Alert alert = wait.until(ExpectedConditions.alertIsPresent());

            alert.accept();

        } catch (Exception e) {

        }
    }
    public void enterCardHolder(String name) {
        driver.findElement(cardHolderName).sendKeys(name);
    }

    public void enterCardNumber(String number) {
        driver.findElement(cardNumber).sendKeys(number);
    }

    public void enterExpiry(String exp) {
        driver.findElement(expiry).sendKeys(exp);
    }

    public void enterCVV(String value) {
        driver.findElement(cvv).sendKeys(value);
    }

    public void clickPay() {
        driver.findElement(payBtn).click();
    }

  

    public String getPaymentMethod() {
        return driver.findElement(paymentMethod).getText();
    }

    public String getReviewTotal() {
        return driver.findElement(reviewTotal).getText();
    }

    public int getReviewItemCount() {
        return driver.findElements(reviewItems).size();
    }

    public void clickConfirmOrder() {
        driver.findElement(confirmOrderBtn).click();
    }

   

    //public String getConfirmationMessage() {
        //return driver.findElement(confirmMessage).getText();
    //}
    public String getConfirmationMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmMessage))
                   .getText();
    }

   
    public int getCartItemCount() {
        return driver.findElements(cartItems).size();
    }

    public int getItemImageCount() {
        return driver.findElements(itemImages).size();
    }

    public void clickIncrease(int index) {
        driver.findElements(increaseButtons).get(index).click();
    }

    public void clickDecrease(int index) {
        driver.findElements(decreaseButtons).get(index).click();
    }

    public void clickRemove(int index) {
        driver.findElements(removeButtons).get(index).click();
    }

    public String getSubtotal() {
        return driver.findElement(subtotal).getText();
    }

    public String getGrandTotal() {
        return driver.findElement(grandTotal).getText();
    }

   

    public void searchCake(String cake) {
        driver.findElement(searchBox).sendKeys(cake);
    }

    public int getSearchResultCount() {
        return driver.findElements(searchResults).size();
    }

  

    public int getActiveStepCount() {
        return driver.findElements(activeSteps).size();
    }

}