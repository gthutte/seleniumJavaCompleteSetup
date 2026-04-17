package org.webtest;
import org.testng.annotations.Test;
import org.example.*;
import java.io.IOException;

public class LoginTest extends BaseClass {



    @Test
    public void openGoogle() throws IOException {
        ConfigReader.loadConfig();

        String url = ConfigReader.prop.getProperty("baseUrl");
        String browser = ConfigReader.prop.getProperty("browser");
        System.out.println("URL: " + url);
        System.out.println("Browser: " + browser);

//        driver.get("https://www.google.com");
//        System.out.println("Title: " + driver.getTitle());
    }
}