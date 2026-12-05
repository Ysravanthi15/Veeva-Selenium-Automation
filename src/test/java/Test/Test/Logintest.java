
package Test;

import Pages.LoginPage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Logintest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {

            driver.manage().window().maximize();

            driver.get("https://www.saucedemo.com/");

            LoginPage login = new LoginPage(driver);

            login.login("standard_user", "secret_sauce");

            String title = driver.getTitle();

            if (title.contains("Swag Labs")) {
                System.out.println("Login test passed");
            } else {
                System.out.println("Login test failed");
            }

        } catch (Exception e) {

            System.out.println(e.getMessage());

        } finally {

            driver.quit();
        }
    }
}
