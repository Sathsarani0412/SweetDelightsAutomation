package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AboutPage;

public class AboutTest extends BaseTest {

    private AboutPage about;

    @BeforeMethod
    public void pageSetup() {

        driver.get(config.getURL() + "/about");

        about = new AboutPage(driver);

        about.clickAboutMenu();
    }

    

    @Test(priority = 1, groups = {"Smoke"})
    public void verifyAboutPageTitle() {

        Assert.assertEquals(
                about.getPageTitle(),
                "About Us"
        );
    }

    @Test(priority = 2, groups = {"Smoke"})
    public void verifyStoryTitle() {

        Assert.assertEquals(
                about.getStoryTitle(),
                "We Bake Happiness Everyday"
        );
    }

   
    @Test(priority = 3, groups = {"Regression"})
    public void verifyStatisticsSection() {

        Assert.assertTrue(about.isYearsExperienceDisplayed());

        Assert.assertTrue(about.isHappyCustomersDisplayed());

        Assert.assertTrue(about.isCustomDesignsDisplayed());

        Assert.assertTrue(about.isFreshIngredientsDisplayed());
    }

    @Test(priority = 4, groups = {"Regression"})
    public void verifyServicesSection() {

        Assert.assertTrue(about.isServicesTitleDisplayed());

        Assert.assertTrue(about.isFastDeliveryDisplayed());

        Assert.assertTrue(about.isFreshIngredientServiceDisplayed());

        Assert.assertTrue(about.isCustomCakesDisplayed());
    }

}