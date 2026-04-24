package com.saucedemo;

import java.time.Duration;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SauceDemoCartTest {

    private String toButtonId(String productName) {
        return "add-to-cart-" + productName.toLowerCase().replace(" ", "-");
    }

    private WebDriver createDriver() {
        try {
            System.out.println("Iniciando navegador Chrome en modo headless...");
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            return new ChromeDriver(options);
        } catch (WebDriverException chromeError) {
            System.out.println("Chrome no disponible: " + chromeError.getMessage());
            System.out.println("Intentando con Firefox en modo headless...");
            FirefoxOptions options = new FirefoxOptions();
            options.addArguments("-headless");
            return new FirefoxDriver(options);
        }
    }

    @Test
    void addFourProductsToCart() {
        WebDriver driver = createDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        List<String> productsToAdd = List.of(
                "Sauce Labs Backpack",
                "Sauce Labs Bike Light",
                "Sauce Labs Bolt T-Shirt",
                "Sauce Labs Fleece Jacket"
        );

        try {
            System.out.println("==============================");
            System.out.println("SELENIUM JAVA - SAUCEDEMO");
            System.out.println("Objetivo: agregar 4 productos al carrito");
            System.out.println("==============================");

            driver.manage().window().maximize();
            driver.get("https://www.saucedemo.com/");

            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("inventory_container")));
            System.out.println("Login correcto");

            for (int index = 0; index < productsToAdd.size(); index++) {
                String productName = productsToAdd.get(index);
                WebElement productContainer = driver.findElement(By.xpath(
                        "//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']"
                ));

                String price = productContainer.findElement(By.className("inventory_item_price")).getText();
                System.out.println("Paso " + (index + 1) + "/4 -> Producto: " + productName + " | Precio: " + price);

                WebElement addButton = driver.findElement(By.id(toButtonId(productName)));
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addButton);

                wait.until(ExpectedConditions.textToBePresentInElementLocated(
                    By.className("shopping_cart_badge"),
                    String.valueOf(index + 1)
                ));

                System.out.println("Carrito actualizado: " + (index + 1));
            }

            String cartBadge = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.className("shopping_cart_badge"))
            ).getText();

            System.out.println("------------------------------");
            System.out.println("RESULTADO FINAL");
            System.out.println("Articulos en el carrito: " + cartBadge);
            Assertions.assertEquals("4", cartBadge, "Se esperaban 4 productos en el carrito");
            System.out.println("Estado: OK");
            System.out.println("Prueba Selenium Java completada con exito");
            System.out.println("==============================");
        } finally {
            driver.quit();
        }
    }
}
