package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class GlobalPropertiesUtil {

    public static String getBaseUrl(String key) throws IOException {

        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("C:\\Users\\chand\\IdeaProjects\\Practice Api Auto\\src\\test\\resources\\Properties\\global.properties");
        prop.load(fis);
        String baseUrl = prop.getProperty(key);
        return baseUrl;
    }
}
