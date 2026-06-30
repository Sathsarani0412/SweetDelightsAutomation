package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.ContactPage;

public class ContactTest extends BaseTest {

    private ContactPage contact;

    @BeforeMethod
    public void pageSetup() {

        driver.get(config.getURL() + "/contact");

        contact = new ContactPage(driver);

        contact.clickContactMenu();
    }

   

    @Test(priority = 1, groups = {"Smoke"})
    public void verifyBannerTitle() {

        Assert.assertEquals(contact.getBannerTitle(), "Contact Us");
    }

    @Test(priority = 2, groups = {"Smoke"})
    public void verifyBreadcrumb() {

        Assert.assertTrue(contact.getBreadcrumb().contains("Contact"));
    }

    @Test(priority = 3, groups = {"Smoke"})
    public void verifyLogoDisplayed() {

        Assert.assertTrue(contact.isLogoDisplayed());
    }

    @Test(priority = 4, groups = {"Smoke"})
    public void verifyCartDisplayed() {

        Assert.assertTrue(contact.isCartDisplayed());
    }

    @Test(priority = 5, groups = {"Smoke"})
    public void verifyOrderButtonDisplayed() {

        Assert.assertTrue(contact.isOrderButtonDisplayed());
    }

    @Test(priority = 6, groups = {"Smoke"})
    public void verifyBannerDisplayed() {

        Assert.assertTrue(contact.isBannerDisplayed());
    }

    @Test(priority = 7, groups = {"Smoke"})
    public void verifyBannerImageDisplayed() {

        Assert.assertTrue(contact.isBannerImageDisplayed());
    }

   

    @Test(priority = 8, groups = {"Regression"})
    public void verifyGetInTouchSection() {

        Assert.assertTrue(contact.isGetInTouchDisplayed());
        Assert.assertTrue(contact.isContactHeadingDisplayed());
    }

    @Test(priority = 9, groups = {"Regression"})
    public void verifyContactHeading() {

        Assert.assertEquals(contact.getContactHeading(),
                "We'd Love To Hear From You");
    }

    @Test(priority = 10, groups = {"Regression"})
    public void verifyLocationInformation() {

        Assert.assertTrue(contact.isLocationDisplayed());

        Assert.assertEquals(contact.getLocation(),
                "123 Sweet Street, Cake City");
    }

    @Test(priority = 11, groups = {"Regression"})
    public void verifyPhoneInformation() {

        Assert.assertTrue(contact.isPhoneDisplayed());

        Assert.assertEquals(contact.getPhoneNumber(),
                "077 123 4567");
    }

    @Test(priority = 12, groups = {"Regression"})
    public void verifyEmailInformation() {

        Assert.assertTrue(contact.isEmailDisplayed());

        Assert.assertEquals(contact.getEmailAddress(),
                "sweetdelights@gmail.com");
    }

    @Test(priority = 13, groups = {"Regression"})
    public void verifyOpeningHours() {

        Assert.assertTrue(contact.isOpeningHoursDisplayed());

        Assert.assertEquals(contact.getOpeningHours(),
                "Everyday : 8.00 AM - 9.00 PM");
    }

    @Test(priority = 14, groups = {"Regression"})
    public void verifyContactFormDisplayed() {

        Assert.assertTrue(contact.isFormDisplayed());
        Assert.assertTrue(contact.isNameFieldDisplayed());
        Assert.assertTrue(contact.isEmailFieldDisplayed());
        Assert.assertTrue(contact.isPhoneFieldDisplayed());
        Assert.assertTrue(contact.isSubjectFieldDisplayed());
        Assert.assertTrue(contact.isMessageFieldDisplayed());
        Assert.assertTrue(contact.isSendButtonDisplayed());
    }

    @Test(priority = 15, groups = {"Regression"})
    public void verifyGoogleMapDisplayed() {

        Assert.assertTrue(contact.isGoogleMapDisplayed());
    }

    @Test(priority = 16, groups = {"Regression"})
    public void verifyFooterDisplayed() {

        Assert.assertTrue(contact.isFooterDisplayed());
        Assert.assertTrue(contact.isFreeDeliveryDisplayed());
        Assert.assertTrue(contact.isFreshlyBakedDisplayed());
        Assert.assertTrue(contact.isQualityIngredientsDisplayed());
        Assert.assertTrue(contact.isSupportDisplayed());
    }

    @Test(priority = 17, groups = {"Regression"})
    public void verifyIconsDisplayed() {

        Assert.assertTrue(contact.isLocationIconDisplayed());
        Assert.assertTrue(contact.isPhoneIconDisplayed());
        Assert.assertTrue(contact.isEmailIconDisplayed());
        Assert.assertTrue(contact.isClockIconDisplayed());
    }

    @Test(priority = 18, groups = {"Regression"})
    public void verifyContactMenuIsActive() {

        Assert.assertTrue(contact.isContactMenuActive());
    }

    @Test(priority = 19, groups = {"Regression"})
    public void verifyInfoBoxCount() {

        Assert.assertEquals(contact.getInfoBoxCount(), 4);
    }

    @Test(priority = 20, groups = {"Regression"})
    public void verifyCartCount() {

        Assert.assertEquals(contact.getCartCount(), "0");
    }

    @Test(priority = 21, groups = {"Regression"})
    public void verifyDescriptionDisplayed() {

        Assert.assertTrue(contact.getDescription()
                .contains("Have questions about cakes"));
    }

    
    @Test(priority = 22, groups = {"Sanity"})
    public void verifyFillContactForm() {

        contact.fillContactForm(
                "Sandani",
                "sandani@gmail.com",
                "0771234567",
                "Birthday Cake",
                "Need a birthday cake for Saturday.");

        Assert.assertTrue(contact.isSendButtonDisplayed());
    }

}