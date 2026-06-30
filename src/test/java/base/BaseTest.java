package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.configReader;

public class BaseTest {


protected  WebDriver driver;

protected configReader config = new configReader();

@BeforeMethod

public void setup() {

    WebDriverManager.chromedriver().setup();

    driver = new ChromeDriver();

    driver.manage().window().maximize();

    driver.manage().timeouts().implicitlyWait(
            Duration.ofSeconds(config.getImplicitWait()));

   

}
public WebDriver getDriver() {
    return driver;
}
@AfterMethod

public void tearDown() throws InterruptedException  {
	Thread.sleep(4000);
	

    if (driver != null) {
    	

        driver.quit();

    }

}


}
