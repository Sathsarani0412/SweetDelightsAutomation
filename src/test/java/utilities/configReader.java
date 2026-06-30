package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class configReader {


Properties properties;

public configReader() {

    properties = new Properties();

    try {

        FileInputStream fis = new FileInputStream(
                "src/test/resources/config/config.properties");

        properties.load(fis);

    } catch (IOException e) {

        e.printStackTrace();
 
    }

}

public String getBrowser() {
    return properties.getProperty("browser");
}

public String getURL() {
    return properties.getProperty("baseUrl");
}

public int getImplicitWait() {
    return Integer.parseInt(properties.getProperty("implicitWait"));
}

public int getPageLoadTimeout() {
    return Integer.parseInt(properties.getProperty("pageLoadTimeout"));
}


}
