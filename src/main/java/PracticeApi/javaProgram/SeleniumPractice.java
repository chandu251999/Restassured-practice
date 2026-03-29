package PracticeApi.javaProgram;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;

public class SeleniumPractice {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        TakesScreenshot t = (TakesScreenshot) driver;
        File src = t.getScreenshotAs(OutputType.FILE);
        File dest = new File("./screenshot/p1.png");



    }
}
