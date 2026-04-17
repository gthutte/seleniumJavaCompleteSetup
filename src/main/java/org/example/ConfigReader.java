package org.example;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    public static Properties prop;

    public static void loadConfig() throws IOException {

        prop = new Properties();

        FileInputStream fis = new FileInputStream(
                "C:/Users/Admin/IdeaProjects/Project_Beta1/config.properties"
        );

        prop.load(fis);
    }
}