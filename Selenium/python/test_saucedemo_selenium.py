from selenium import webdriver
from selenium.common.exceptions import WebDriverException
from selenium.webdriver.common.by import By
from selenium.webdriver.support import expected_conditions as EC
from selenium.webdriver.support.ui import WebDriverWait


PRODUCTS_TO_ADD = [
    "Sauce Labs Backpack",
    "Sauce Labs Bike Light",
    "Sauce Labs Bolt T-Shirt",
    "Sauce Labs Fleece Jacket",
]


def create_driver():
    """Try Chrome first, then Firefox as fallback."""
    try:
        print("Iniciando navegador Chrome...")
        return webdriver.Chrome()
    except WebDriverException as chrome_error:
        print(f"Chrome no disponible: {chrome_error}")
        print("Intentando con Firefox...")
        return webdriver.Firefox()


def main():
    driver = create_driver()
    wait = WebDriverWait(driver, 10)

    try:
        driver.maximize_window()
        driver.get("https://www.saucedemo.com/")

        driver.find_element(By.ID, "user-name").send_keys("standard_user")
        driver.find_element(By.ID, "password").send_keys("secret_sauce")
        driver.find_element(By.ID, "login-button").click()

        wait.until(EC.presence_of_element_located((By.ID, "inventory_container")))
        print("Login correcto")

        for product_name in PRODUCTS_TO_ADD:
            product_container = driver.find_element(
                By.XPATH,
                f"//div[text()='{product_name}']/ancestor::div[@class='inventory_item']",
            )
            price = product_container.find_element(By.CLASS_NAME, "inventory_item_price").text
            print(f"Producto: {product_name} | Precio: {price}")
            product_container.find_element(By.TAG_NAME, "button").click()

        cart_badge = wait.until(
            EC.presence_of_element_located((By.CLASS_NAME, "shopping_cart_badge"))
        ).text
        print(f"Articulos en el carrito: {cart_badge}")

        assert cart_badge == "4", f"Se esperaban 4 productos, pero hay {cart_badge}"
        print("Prueba Selenium Python completada con exito")
    finally:
        driver.quit()


if __name__ == "__main__":
    main()
