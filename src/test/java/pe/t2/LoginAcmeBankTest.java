package pe.t2;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.nio.file.Paths;
import java.time.Duration;

public class LoginAcmeBankTest {

    private WebDriver driver;

    @BeforeEach
    void setUp() {
        // 1 y 2. Configurar e inicializar el WebDriver para Chrome
        driver = new ChromeDriver();

        // 3. Maximizar ventana
        driver.manage().window().maximize();

        // 4. Eliminar cookies
        driver.manage().deleteAllCookies();

        // 5. Implicit wait de 10 segundos
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // 6. Navegar a la página del ejercicio
        String url = Paths.get("login_acmebank.html").toAbsolutePath().toUri().toString();
        driver.get(url);
    }

    @Test
    void paginaLoginCargaCorrectamente() {
        Assertions.assertEquals("ACME Bank - Login", driver.getTitle());
    }
}