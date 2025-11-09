package stepDefinitions;

import io.cucumber.java.After;

import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SauceDemoSteps {
	private WebDriver driver;
	private WebDriverWait wait; 

	@Before
	public void setup() {
		System.setProperty("webdriver.gecko.driver", "D:\\Programas\\Driver\\geckodriver-v0.36.0-win32");
		WebDriverManager.firefoxdriver().setup();
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
	}
	
	@After
	public void tearDown() {
		driver.quit();
	}
	
	
	//Steps de login
    @Given("que estoy en la página de inicio de sesión")
    public void abrirPaginaLogin() {
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @When("ingreso el usuario {string} y la contraseña {string}")
    public void ingresoCredenciales(String usuario, String contrasena) {
        driver.findElement(By.id("user-name")).sendKeys(usuario);
        driver.findElement(By.id("password")).sendKeys(contrasena);
    }

    @When("hago clic en el botón de {string}")
    public void hagoClicEnLogin(String boton) {
        driver.findElement(By.id("login-button")).click();
    }

    @Then("debo ser redirigido a la página de inventario")
    public void verificarRedireccion() {
        String url = driver.getCurrentUrl();
        assertTrue(url.contains("inventory.html"), "La URL no es la esperada");
    }

    @Then("debo ver la lista de productos")
    public void verificarProductos() {
        boolean productoVisible = driver.getPageSource().contains("Sauce Labs Backpack");
        assertTrue(productoVisible, "No se encontró la lista de productos");
    }
    
    
    //Steps de Carrito
    @Given("que estoy logueado en SauceDemo")
    public void que_estoy_logueado_en_saucedemo() {
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_list")));
    }

    @When("agrego el producto {string} al carrito")
    public void agrego_el_producto_al_carrito(String producto) {
        driver.findElement(By.xpath("//div[text()='" + producto + "']/ancestor::div[@class='inventory_item']//button")).click();
    }

    @When("elimino el producto del carrito")
    public void elimino_el_producto_del_carrito() {
        driver.findElement(By.className("shopping_cart_link")).click();
        driver.findElement(By.xpath("//button[text()='Remove']")).click();
    }

    @Then("el carrito debe estar vacío")
    public void el_carrito_debe_estar_vacío() {
        boolean vacio = driver.findElements(By.className("cart_item")).isEmpty();
        assertTrue(vacio, "El carrito no está vacío");
    }
}
