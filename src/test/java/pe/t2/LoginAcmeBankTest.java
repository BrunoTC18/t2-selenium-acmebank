package pe.t2;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

public class LoginAcmeBankTest {

    private WebDriver driver;

    @BeforeEach
    void setUp() throws Exception {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        String url = Paths.get("login_acmebank.html")
                .toAbsolutePath()
                .toUri()
                .toString();
        driver.get(url);

        guardarCaptura("01-configuracion-webdriver.png");
    }

    @Test
    void paginaLoginCargaCorrectamente() {
        Assertions.assertEquals("ACME Bank - Login", driver.getTitle());
    }

    @Test
    void escenario1_loginExitoso() throws Exception {
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("12345");
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();
        Assertions.assertEquals("Bienvenido, admin", mensaje);

        guardarCaptura("02-login-exitoso.png");
    }

    @Test
    void escenario2_credencialesInvalidas() throws Exception {
        driver.findElement(By.id("username")).sendKeys("usuarioIncorrecto");
        driver.findElement(By.id("password")).sendKeys("claveIncorrecta");
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();
        Assertions.assertEquals("Credenciales inv\u00e1lidas", mensaje);

        guardarCaptura("03-credenciales-invalidas.png");
    }

    @Test
    void escenario3_camposVacios() throws Exception {
        driver.findElement(By.id("loginBtn")).click();

        String mensaje = driver.findElement(By.id("mensaje")).getText();
        Assertions.assertEquals("Todos los campos son obligatorios", mensaje);

        guardarCaptura("04-campos-vacios.png");
    }

    private void guardarCaptura(String nombreArchivo) throws Exception {
        Path carpeta = Paths.get("evidencias");
        Files.createDirectories(carpeta);

        File captura = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Files.copy(captura.toPath(), carpeta.resolve(nombreArchivo),
                StandardCopyOption.REPLACE_EXISTING);
    }

    @AfterEach
    void cerrarNavegador() throws Exception {
        if (driver != null) {
            try {
                guardarCaptura("05-cierre-sesion.png");
            } finally {
                driver.quit();
                driver = null;
            }
        }
    }
}