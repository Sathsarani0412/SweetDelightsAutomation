package tests;

import java.util.Arrays;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;

public class HomeTest extends BaseTest {

    HomePage homePage;

    @BeforeMethod
    public void pageSetup() {

        driver.get(config.getURL());

        homePage = new HomePage(driver);
    }

    

    @Test(priority = 1, groups = {"Smoke"})
    public void verifyHomePageTitle() {

        Assert.assertEquals(homePage.getPageTitle(), "Sweet Delights");
    }

    @Test(priority = 2, groups = {"Smoke"})
    public void verifyLogoDisplayed() {

        Assert.assertTrue(homePage.isLogoDisplayed());
    }

    @Test(priority = 3, groups = {"Smoke"})
    public void verifySearchBoxDisplayed() {

        Assert.assertTrue(homePage.isSearchBoxDisplayed());
    }

    @Test(priority = 4, groups = {"Smoke"})
    public void verifyOrderButtonDisplayed() {

        Assert.assertTrue(homePage.isOrderNowButtonDisplayed());
    }

    @Test(priority = 5, groups = {"Smoke"})
    public void verifyHeroBannerDisplayed() {

        Assert.assertTrue(homePage.isHeroBannerDisplayed());
    }

    @Test(priority = 6, groups = {"Smoke"})
    public void verifyCartIconDisplayed() {

        Assert.assertTrue(homePage.isCartIconDisplayed());
    }

    @Test(priority = 7, groups = {"Smoke"})
    public void verifyFooterDisplayed() {

        Assert.assertTrue(homePage.isFooterDisplayed());
    }

   

    @Test(priority = 8, groups = {"Regression"})
    public void verifyFeaturedTopDisplayed() {

        Assert.assertTrue(homePage.isFeaturedTopDisplayed());
    }

    @Test(priority = 9, groups = {"Regression"})
    public void verifyFeaturedTopText() {

        String expected =
                "OUR SPECIALS\n" +
                "Featured Cakes\n" +
                "Handcrafted with love for your special moments";

        Assert.assertEquals(homePage.getFeaturedTopText(), expected);
    }

    @Test(priority = 10, groups = {"Regression"})
    public void verifyCakeNames() {

        List<String> expected = Arrays.asList(
                "Vanilla Cake",
                "Chocolate Cake",
                "Cupcake",
                "Butterscotch Cake");

        Assert.assertEquals(homePage.getCakeNames(), expected);
    }

    @Test(priority = 11, groups = {"Regression"})
    public void verifyCakePrices() {

        List<String> expected = Arrays.asList(
                "Rs. 2300",
                "Rs. 2300",
                "Rs. 1200",
                "Rs. 2400");

        Assert.assertEquals(homePage.getCakePrices(), expected);
    }

    @Test(priority = 12, groups = {"Regression"})
    public void verifyCakeDescriptions() {

        List<String> expected = Arrays.asList(
                "Filled with vanilla test",
                "Chocolate flavor cake",
                "Cupcake with strawberry topping",
                "Filled with butter flavor");

        Assert.assertEquals(homePage.getCakeDescriptions(), expected);
    }

    @Test(priority = 13, groups = {"Regression"})
    public void verifyFeaturesCakeCount() {

        Assert.assertEquals(homePage.getCakeCardCount(), 4);
    }

    @Test(priority = 14, groups = {"Regression"})
    public void verifySearchCake() {

        homePage.searchCake("CupCake");

        Assert.assertEquals(homePage.getSearchText(), "CupCake");
    }

   
    @Test(priority = 15, groups = {"Sanity"})
    public void verifyAddtoCartButtonDisplayed() {

        Assert.assertTrue(homePage.isAddtoCartButtonDisplayed());
    }

    @Test(priority = 16, groups = {"Sanity"})
    public void verifyAddToCart() {

        homePage.clickFirstAddToCart();

        String alertText = homePage.acceptAlert();

        Assert.assertEquals(alertText, "Vanilla Cake added to cart");

        Assert.assertEquals(homePage.getCartCount(), "1");
    }

    

    @Test(priority = 17, groups = {"Regression"})
    public void verifyClickHome() {

        homePage.clickHome();

        Assert.assertEquals(driver.getCurrentUrl(),
                "http://localhost:3000/");
    }

    @Test(priority = 18, groups = {"Regression"})
    public void verifyClickCakes() {

        homePage.clickCakes();

        Assert.assertEquals(driver.getCurrentUrl(),
                "http://localhost:3000/cakes");
    }

    @Test(priority = 19, groups = {"Regression"})
    public void verifyClickAbout() {

        homePage.clickAbout();

        Assert.assertEquals(driver.getCurrentUrl(),
                "http://localhost:3000/about");
    }

    @Test(priority = 20, groups = {"Regression"})
    public void verifyClickCustomCakes() {

        homePage.clickCustomCakes();

        Assert.assertEquals(driver.getCurrentUrl(),
                "http://localhost:3000/custom-cakes");
    }

    @Test(priority = 21, groups = {"Regression"})
    public void verifyClickContacts() {

        homePage.clickContact();

        Assert.assertEquals(driver.getCurrentUrl(),
                "http://localhost:3000/contact");
    }

    @Test(priority = 22, groups = {"Regression"})
    public void verifyClickOrderNow() {

        homePage.clickOrderNow();

        Assert.assertEquals(driver.getCurrentUrl(),
                "http://localhost:3000/order");
    }

}