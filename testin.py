from selenium import webdriver
from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC
from selenium.common.exceptions import WebDriverException

def create_driver():
    """Try Chrome first, then Firefox as a fallback on Linux environments."""
    try:
        print("Iniciando navegador Chrome...")
        return webdriver.Chrome()
    except WebDriverException as chrome_error:
        print(f"Chrome no disponible: {chrome_error}")
        print("Intentando con Firefox...")
        return webdriver.Firefox()


driver = create_driver()
driver.maximize_window()
driver.get("https://www.saucedemo.com/")

wait = WebDriverWait(driver, 10)

try:
    # Login exitoso
    driver.find_element(By.ID, "user-name").send_keys("standard_user")
    driver.find_element(By.ID, "password").send_keys("secret_sauce")
    driver.find_element(By.ID, "login-button").click()

    wait.until(EC.presence_of_element_located((By.ID, "inventory_container")))
    assert "Swag Labs" in driver.title

    # Esperar productos a que se despliegue
    wait.until(EC.presence_of_all_elements_located((By.CLASS_NAME, "inventory_item_name")))

    # Obtener contenedor del producto
    product_container = driver.find_element(
        By.XPATH,
        "//div[text()='Sauce Labs Bolt T-Shirt']/ancestor::div[@class='inventory_item']"
    )

    # Obtener precio del producto
    price = product_container.find_element(By.CLASS_NAME, "inventory_item_price").text
    print("Precio:", price)

    # Agregar al carrito
    product_container.find_element(By.TAG_NAME, "button").click()

    # Validar carrito
    cart_badge = wait.until(
        EC.presence_of_element_located((By.CLASS_NAME, "shopping_cart_badge"))
    ).text

    assert cart_badge == "1"
    print("Producto agregado correctamente")

finally:
    driver.quit()