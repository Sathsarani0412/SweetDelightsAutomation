package tests;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;




import base.BaseTest;
import pages.CakesPage;

public class CakesTest extends BaseTest {

    CakesPage cakesPage;

    @BeforeMethod
    public void pageSetup() {

        cakesPage = new CakesPage(driver);
        driver.get(config.getURL() + "/cakes");

    }

    @Test(priority = 1, groups = {"Smoke"})
    public void verifyPageTitle() {

        AssertJUnit.assertEquals(cakesPage.getPageTitle(),
                "Cakes - Sweet Delights");

    }

    @Test(priority = 2, groups = {"Smoke"})
    public void verifyLogoDisplayed() {

        AssertJUnit.assertTrue(cakesPage.isLogoDisplayed());

    }

    @Test(priority = 3, groups = {"Smoke"})
    public void verifyTopHeaderDisplayed() {

        AssertJUnit.assertTrue(cakesPage.isTopHeaderDisplayed());

    }

    @Test(priority = 4, groups = {"Smoke"})
    public void verifyNavbarSearchDisplayed() {

        AssertJUnit.assertTrue(cakesPage.isNavbarSearchDisplayed());

    }

    @Test(priority = 5, groups = {"Smoke"})
    public void verifyCartIconDisplayed() {

        AssertJUnit.assertTrue(cakesPage.isCartIconDisplayed());

    }

    @Test(priority = 6, groups = {"Smoke"})
    public void verifyOrderButtonDisplayed() {

        AssertJUnit.assertTrue(cakesPage.isOrderNowButtonDisplayed());

    }

    @Test(priority = 7, groups = {"Smoke"})
    public void verifyBannerDisplayed() {

        AssertJUnit.assertTrue(cakesPage.isBannerDisplayed());

    }

    @Test(priority = 8, groups = {"Smoke"})
    public void verifySidebarDisplayed() {

        AssertJUnit.assertTrue(cakesPage.isSidebarDisplayed());

    }

    @Test(priority = 9, groups = {"Regression"})
    public void verifySidebarSearchDisplayed() {

        AssertJUnit.assertTrue(cakesPage.isSidebarSearchDisplayed());

    }

    @Test(priority = 10, groups = {"Regression"})
    public void verifySortButtonDisplayed() {

        AssertJUnit.assertTrue(cakesPage.isSortButtonDisplayed());

    }

    @Test(priority = 11, groups = {"Regression"})
    public void verifyCakeCardsDisplayed() {

        AssertJUnit.assertTrue(cakesPage.areCakeCardsDisplayed());

    }

    @Test(priority = 12, groups = {"Regression"})
    public void verifyCakeCardCount() {

        AssertJUnit.assertTrue(cakesPage.getCakeCardCount() > 0);

    }

    @Test(priority = 13, groups = {"Regression"})
    public void verifyAddress() {

        AssertJUnit.assertEquals(
                cakesPage.getAddress(),
                "123 Sweet Street, Cake City");

    }

    @Test(priority = 14, groups = {"Regression"})
    public void verifyPhoneNumber() {

        AssertJUnit.assertEquals(
                cakesPage.getPhoneNumber(),
                "077 123 4567");

    }

    @Test(priority = 15, groups = {"Regression"})
    public void verifySearchHeading() {

        AssertJUnit.assertEquals(
                cakesPage.getSearchHeading(),
                "Search");

    }

    @Test(priority = 16, groups = {"Regression"})
    public void verifyCategoryHeading() {

        AssertJUnit.assertEquals(
                cakesPage.getCategoryHeading(),
                "Categories");

    }

    @Test(priority = 17, groups = {"Regression"})
    public void verifyOccasionHeading() {

        AssertJUnit.assertEquals(
                cakesPage.getOccasionHeading(),
                "Occasion");

    }

    @Test(priority = 18, groups = {"Regression"})
    public void verifyCakeTopText() {

        AssertJUnit.assertEquals(
                cakesPage.getCakesTopText(),
                "Freshly baked premium cakes");

    }

    @Test(priority = 19, groups = {"Regression"})
    public void verifyCakeNamesNotEmpty() {

        List<String> names = cakesPage.getCakeNames();

        for(String name : names) {

            AssertJUnit.assertFalse(name.isEmpty());

        }

    }

    @Test(priority = 20, groups = {"Regression"})
    public void verifyCakeDescriptionsNotEmpty() {

        List<String> descriptions = cakesPage.getCakeDescriptions();

        for(String description : descriptions) {

            AssertJUnit.assertFalse(description.isEmpty());

        }

    }

    @Test(priority = 21, groups = {"Regression"})
    public void verifyCakePricesDisplayed() {

        List<String> prices = cakesPage.getCakePrices();

        for(String price : prices) {

            AssertJUnit.assertTrue(price.startsWith("Rs."));

        }

    }

    @Test(priority = 22, groups = {"Regression"})
    public void verifyCakeImagesLoaded() {

        AssertJUnit.assertEquals(
                cakesPage.getCakeImageCount(),
                cakesPage.getCakeCardCount());

    }

    @Test(priority = 23, groups = {"Regression"})
    public void verifyCategoriesDisplayed() {

        List<String> categories = cakesPage.getCategories();

        AssertJUnit.assertTrue(categories.contains("All Cakes"));
        AssertJUnit.assertTrue(categories.contains("Chocolate"));
        AssertJUnit.assertTrue(categories.contains("Fruit Cakes"));

        AssertJUnit.assertTrue(categories.contains("Cheesecake"));
        AssertJUnit.assertTrue(categories.contains("Cup Cakes"));

    }

    @Test(priority = 24, groups = {"Regression"})
    public void verifyOccasionLabelsDisplayed() {

        List<String> occasions = cakesPage.getOccasionLabels();

        AssertJUnit.assertTrue(occasions.contains("Birthday"));

        AssertJUnit.assertTrue(occasions.contains("Wedding"));

        AssertJUnit.assertTrue(occasions.contains("Anniversary"));

        AssertJUnit.assertTrue(occasions.contains("Party"));

    }

    @Test(priority = 25, groups = {"Regression"})
    public void verifyOccasionCheckboxCount() {

        AssertJUnit.assertEquals(
                cakesPage.getCheckboxCount(),
                4);

    }

    @Test(priority = 26, groups = {"Regression"})
    public void verifyNavbarSearchWorks() {

        cakesPage.searchFromNavbar("Chocolate");

        AssertJUnit.assertTrue(
                cakesPage.getCakeCardCount() > 0);

    }

    @Test(priority = 27, groups = {"Regression"})
    public void verifySidebarSearchWorks() {

        cakesPage.searchFromSidebar("Vanilla");

        AssertJUnit.assertTrue(
                cakesPage.getCakeCardCount() > 0);

    }

    @Test(priority = 28, groups = {"Sanity"})
    public void verifyOrderButtonNavigation() {

        cakesPage.clickOrderNow();

        AssertJUnit.assertTrue(
                driver.getCurrentUrl().contains("/order"));

    }

    @Test(priority = 29, groups = {"Regression"})
    public void verifyHomeNavigation() {

        cakesPage.clickHome();

        AssertJUnit.assertEquals(
                driver.getCurrentUrl(),
                "http://localhost:3000/");

    }

    @Test(priority = 30, groups = {"Regression"})
    public void verifyAboutNavigation() {

        cakesPage.clickAbout();

        AssertJUnit.assertTrue(
                driver.getCurrentUrl().contains("/about"));

    }

    @Test(priority = 31, groups = {"Regression"})
    public void verifyContactNavigation() {

        cakesPage.clickContact();

        AssertJUnit.assertTrue(
                driver.getCurrentUrl().contains("/contact"));

    }

    @Test(priority = 32, groups = {"Sanity"})
    public void verifyAddToCart() {

        cakesPage.clickFirstAddToCart();

        String alertText = cakesPage.acceptAlert();

        AssertJUnit.assertTrue(
                alertText.contains("added to cart"));

    }

}
