package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class BaseTestDemo extends BaseTest {

@Test

public void openWebsite() {

    String title = driver.getTitle();

    System.out.println(title);

    Assert.assertTrue(driver.getCurrentUrl().contains("localhost"));

}
 

}
