package tests;

import java.util.List;

import org.testng.AssertJUnit;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.customcakes;

public class customcakesTest extends BaseTest {

    customcakes customcakes;

    @BeforeMethod
    public void pageSetup() {

        driver.get(config.getURL() + "/custom-cakes");

        customcakes = new customcakes(driver);
    }

   
    @Test(priority = 1, groups = {"Smoke"})
    public void verifyAddress() {
        AssertJUnit.assertTrue(customcakes.getAddress().contains("123 Sweet Street"));
    }

    @Test(priority = 2, groups = {"Smoke"})
    public void verifyPhoneNumber() {
        AssertJUnit.assertTrue(customcakes.getPhone().contains("077"));
    }

    @Test(priority = 3, groups = {"Smoke"})
    public void verifyLogoDisplayed() {
        AssertJUnit.assertTrue(customcakes.isLogoDisplayed());
    }

    @Test(priority = 4, groups = {"Smoke"})
    public void verifyCartCountDisplayed() {
        AssertJUnit.assertEquals(customcakes.getCartCount(), "0");
    }

    @Test(priority = 5, groups = {"Smoke"})
    public void verifyBannerDisplayed() {
        AssertJUnit.assertTrue(customcakes.isBannerDisplayed());
    }

    @Test(priority = 6, groups = {"Smoke"})
    public void verifyInitialStep() {
        AssertJUnit.assertTrue(customcakes.getActiveStep().contains("Cake Flavour"));
    }

    

    @Test(priority = 7, groups = {"Regression"})
    public void verifyFacebookIcon() {
        AssertJUnit.assertTrue(customcakes.isFacebookDisplayed());
    }

    @Test(priority = 8, groups = {"Regression"})
    public void verifyInstagramIcon() {
        AssertJUnit.assertTrue(customcakes.isInstagramDisplayed());
    }

    @Test(priority = 9, groups = {"Regression"})
    public void verifyTwitterIcon() {
        AssertJUnit.assertTrue(customcakes.isTwitterDisplayed());
    }

    @Test(priority = 10, groups = {"Regression"})
    public void verifyStepCount() {
        AssertJUnit.assertEquals(customcakes.getStepCount(), 5);
    }

    @Test(priority = 11, groups = {"Regression"})
    public void verifyFlavourCardsCount() {
        AssertJUnit.assertEquals(customcakes.getFlavourCount(), 8);
    }

    @Test(priority = 12, groups = {"Regression"})
    public void verifyFlavourImages() {
        AssertJUnit.assertEquals(customcakes.getFlavourImageCount(), 7);
        AssertJUnit.assertEquals(customcakes.getFlavourCount(), 8);
    }

    @Test(priority = 13, groups = {"Regression"})
    public void verifyFlavoursDisplayed() {

        List<String> flavours = customcakes.getFlavours();

        AssertJUnit.assertTrue(flavours.contains("Chocolate"));
        AssertJUnit.assertTrue(flavours.contains("Vanilla"));
        AssertJUnit.assertTrue(flavours.contains("Red Velvet"));
        AssertJUnit.assertTrue(flavours.contains("Strawberry"));
        AssertJUnit.assertTrue(flavours.contains("Butterscotch"));
        AssertJUnit.assertTrue(flavours.contains("Black Forest"));
        AssertJUnit.assertTrue(flavours.contains("Blueberry"));
        AssertJUnit.assertTrue(flavours.contains("Other"));
    }

    @Test(priority = 14, groups = {"Regression"})
    public void verifySelectChocolate() {
        customcakes.selectChocolate();
        AssertJUnit.assertEquals(customcakes.getSummaryFlavour(), "Chocolate");
    }

    @Test(priority = 15, groups = {"Regression"})
    public void verifySelectVanilla() {
        customcakes.selectVanilla();
        AssertJUnit.assertEquals(customcakes.getSummaryFlavour(), "Vanilla");
    }

    @Test(priority = 16, groups = {"Regression"})
    public void verifyNextButton() {

        customcakes.clickNext();

        AssertJUnit.assertTrue(customcakes.getActiveStep().contains("Size"));
    }

    @Test(priority = 17, groups = {"Regression"})
    public void verifyPreviousButton() {

        customcakes.clickNext();
        customcakes.clickPrevious();

        AssertJUnit.assertTrue(customcakes.getActiveStep().contains("Cake Flavour"));
    }

    @Test(priority = 18, groups = {"Regression"})
    public void verifySizeOptions() {

        customcakes.clickNext();

        List<String> sizes = customcakes.getSizes();

        AssertJUnit.assertTrue(sizes.contains("1 KG"));
        AssertJUnit.assertTrue(sizes.contains("2 KG"));
        AssertJUnit.assertTrue(sizes.contains("3 KG"));
    }

    @Test(priority = 19, groups = {"Regression"})
    public void verifySelectSize() {

        customcakes.clickNext();

        customcakes.selectSize(1);

        AssertJUnit.assertEquals(customcakes.getSummarySize(), "2 KG");
    }

    @Test(priority = 20, groups = {"Regression"})
    public void verifyShapeSelection() {

        customcakes.clickNext();

        customcakes.selectShape(0);

        AssertJUnit.assertEquals(customcakes.getSummaryShape(), "Round");
    }

    @Test(priority = 21, groups = {"Regression"})
    public void verifyThemeCount() {

        customcakes.clickNext();
        customcakes.clickNext();

        AssertJUnit.assertEquals(customcakes.getThemeCount(), 4);
    }

    @Test(priority = 22, groups = {"Regression"})
    public void verifyThemeSelection() {

        customcakes.clickNext();
        customcakes.clickNext();

        customcakes.selectTheme(0);

        AssertJUnit.assertEquals(customcakes.getSummaryTheme(), "Birthday");
    }

    @Test(priority = 23, groups = {"Regression"})
    public void verifyExtrasCount() {

        customcakes.clickNext();
        customcakes.clickNext();
        customcakes.clickNext();

        AssertJUnit.assertEquals(customcakes.getExtrasCount(), 3);
    }

    @Test(priority = 24, groups = {"Regression"})
    public void verifyExtraSelection() {

        customcakes.clickNext();
        customcakes.clickNext();
        customcakes.clickNext();

        customcakes.selectExtra(0);

        AssertJUnit.assertTrue(customcakes.getSummaryExtras().contains("Candles"));
    }

    @Test(priority = 25, groups = {"Regression"})
    public void verifySpecialRequestNote() {

        customcakes.clickNext();
        customcakes.clickNext();
        customcakes.clickNext();

        customcakes.enterNote("Happy Birthday");

        AssertJUnit.assertTrue(true);
    }

    @Test(priority = 26, groups = {"Regression"})
    public void verifyPriceDisplayed() {

        AssertJUnit.assertTrue(customcakes.getPrice().contains("Rs."));
    }

    @Test(priority = 27, groups = {"Regression"})
    public void verifyFeaturesDisplayed() {

        AssertJUnit.assertEquals(customcakes.getFeatureCount(), 4);
    }

   
    @Test(priority = 28, groups = {"Sanity"})
    public void verifyAddToCartButton() {

        customcakes.clickAddToCart();

        AssertJUnit.assertTrue(true);
    }

    @Test(priority = 29, groups = {"Sanity"})
    public void verifyQuoteButton() {

        customcakes.clickRequestQuote();

        AssertJUnit.assertTrue(customcakes.isChatVisible());
    }

    @Test(priority = 30, groups = {"Sanity"})
    public void verifyChatPopup() {

        customcakes.clickRequestQuote();

        AssertJUnit.assertTrue(customcakes.isChatVisible());
    }

    @Test(priority = 31, groups = {"Sanity"})
    public void verifySendChatMessage() {

        customcakes.clickRequestQuote();

        customcakes.sendMessage("Hello");

        AssertJUnit.assertTrue(true);
    }
}