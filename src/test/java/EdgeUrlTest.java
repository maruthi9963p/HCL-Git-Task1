public class EdgeUrlTest {
package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

    public class EdgeUrlTest {

        @Test
        public void verifyFlipkartUrl() {

            WebDriverManager.edgedriver().setup();
            WebDriver driver = new EdgeDriver();

            try {
                driver.get("https://www.flipkart.com");

                String actualUrl = driver.getCurrentUrl();
                System.out.println(actualUrl);

                assertTrue(actualUrl.contains("flipkart.com"));

            } finally {
                driver.quit();
            }
        }
    }
}

