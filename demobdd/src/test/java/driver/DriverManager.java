package driver;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;

public class DriverManager {

   public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

   public static void initilizeDriver(){
        driver.set(new ChromeDriver());
   }

   public static WebDriver getDriver(){
      return driver.get();
   }

   public static void quitDriver(){
       driver.get().quit();
       driver.remove();
   }

}
