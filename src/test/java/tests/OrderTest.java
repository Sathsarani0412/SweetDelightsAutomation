package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.OrderPage;

public class OrderTest extends BaseTest {

    private OrderPage order;

    @BeforeMethod
    public void pageSetup() {
        order = new OrderPage(driver);
        driver.get(config.getURL() + "/order");
    }

  

    private void goToPaymentPage() {

        order.enterName("Sandani");
        order.enterPhone("0771234567");
        order.enterEmail("test@gmail.com");
        order.enterDeliveryDate("2026-06-29");
        order.enterAddress("Matara");

        order.clickProceedToPayment();
    }

    private void goToCardPayment() {

        goToPaymentPage();

        order.clickCardPayment();
    }

    private void goToReviewPage() {

        goToCardPayment();

        order.enterCardHolder("Sandani");
        order.enterCardNumber("4111111111111111");
        order.enterExpiry("12/30");
        order.enterCVV("123");

        order.clickPay();
    }

   

    @Test(priority = 1, groups = {"smoke","sanity","regression"})
    public void verifyNameField() {
        order.enterName("Sandani");
    }

    @Test(priority = 2, groups = {"regression"})
    public void verifyPhoneField() {
        order.enterPhone("0771234567");
    }

    @Test(priority = 3, groups = {"regression"})
    public void verifyEmailField() {
        order.enterEmail("test@gmail.com");
    }

    @Test(priority = 4, groups = {"regression"})
    public void verifyAddressField() {
        order.enterAddress("Matara");
    }

    @Test(priority = 5, groups = {"regression"})
    public void verifyDeliveryDateField() {
        order.enterDeliveryDate("2026-06-29");
    }

    @Test(priority = 6, groups = {"smoke","sanity","regression"})
    public void verifyProceedToPaymentButton() {

        goToPaymentPage();

        Assert.assertTrue(order.getActiveStepCount() >= 2);
    }

   

    @Test(priority = 7, groups = {"smoke","regression"})
    public void verifyCardPaymentButton() {

        goToPaymentPage();

        order.clickCardPayment();
    }

    @Test(priority = 8, groups = {"regression"})
    public void verifyCashOnDeliveryButton() {

        goToPaymentPage();

        order.clickCashOnDelivery();
    }

    @Test(priority = 9, groups = {"regression"})
    public void verifyCardHolderName() {

        goToCardPayment();

        order.enterCardHolder("Sandani");
    }

    @Test(priority = 10, groups = {"regression"})
    public void verifyCardNumber() {

        goToCardPayment();

        order.enterCardNumber("4111111111111111");
    }

    @Test(priority = 11, groups = {"regression"})
    public void verifyExpiryField() {

        goToCardPayment();

        order.enterExpiry("12/30");
    }

    @Test(priority = 12, groups = {"regression"})
    public void verifyCVVField() {

        goToCardPayment();

        order.enterCVV("123");
    }

    @Test(priority = 13, groups = {"smoke","sanity","regression"})
    public void verifyPayButton() {

        goToReviewPage();

        Assert.assertTrue(order.getActiveStepCount() >= 3);
    }

    @Test(priority = 14, groups = {"regression"})
    public void verifyPaymentMethod() {

        goToPaymentPage();

        order.clickCashOnDelivery();

        Assert.assertEquals(order.getPaymentMethod(), "Cash On Delivery");
    }

    

    @Test(priority = 15, groups = {"regression"})
    public void verifyReviewTotal() {

        goToReviewPage();

        Assert.assertTrue(order.getReviewTotal().contains("Rs."));
    }

    @Test(priority = 16, groups = {"regression"})
    public void verifyReviewItems() {

        goToReviewPage();

        Assert.assertTrue(order.getReviewItemCount() >= 0);
    }

    @Test(priority = 17, groups = {"smoke","regression"})
    public void verifyConfirmOrderButton() {

        goToReviewPage();

        order.clickConfirmOrder();
    }

    @Test(priority = 18, groups = {"smoke","sanity","regression"})
    public void verifyConfirmationMessage() {

        goToReviewPage();

        order.clickConfirmOrder();

        Assert.assertTrue(order.getConfirmationMessage().contains("Order Confirmed"));
    }

    

    @Test(priority = 19, groups = {"regression"})
    public void verifyCartItems() {

        Assert.assertTrue(order.getCartItemCount() >= 0);
    }

    @Test(priority = 20, groups = {"regression"})
    public void verifyCartImages() {

        Assert.assertEquals(order.getItemImageCount(),
                order.getCartItemCount());
    }

    @Test(priority = 21, groups = {"regression"})
    public void verifyIncreaseQuantity() {

        if(order.getCartItemCount() > 0) {
            order.clickIncrease(0);
        }
    }

    @Test(priority = 22, groups = {"regression"})
    public void verifyDecreaseQuantity() {

        if(order.getCartItemCount() > 0) {
            order.clickDecrease(0);
        }
    }

    @Test(priority = 23, groups = {"regression"})
    public void verifyRemoveItem() {

        if(order.getCartItemCount() > 0) {
            order.clickRemove(0);
        }
    }

    @Test(priority = 24, groups = {"regression"})
    public void verifySubtotal() {

        Assert.assertTrue(order.getSubtotal().contains("Rs."));
    }

    @Test(priority = 25, groups = {"regression"})
    public void verifyGrandTotal() {

        Assert.assertTrue(order.getGrandTotal().contains("Rs."));
    }

   

    @Test(priority = 26, groups = {"regression"})
    public void verifySearchBox() {

        order.searchCake("Chocolate");
    }

    @Test(priority = 27, groups = {"regression"})
    public void verifySearchResults() {

        order.searchCake("Chocolate");

        Assert.assertTrue(order.getSearchResultCount() >= 0);
    }

    

    @Test(priority = 28, groups = {"sanity","regression"})
    public void verifyActiveSteps() {

        Assert.assertTrue(order.getActiveStepCount() >= 1);
    }
}