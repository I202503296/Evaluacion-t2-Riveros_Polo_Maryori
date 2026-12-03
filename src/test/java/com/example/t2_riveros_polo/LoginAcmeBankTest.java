package com.example.t2_riveros_polo;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class LoginAcmeBankTest {

    private static WebDriver driver;

    @BeforeAll
    static void configurarWebDriver() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        File archivoHtml = new File("src/main/resources/login_acmebank.html");
        driver.get(archivoHtml.toURI().toString());
    }

    @Test
    @Order(0)
    void verificarCargaPagina() {
        assertEquals("ACME Bank - Login", driver.getTitle());
    }
    @Test
    @Order(1)
    void escenario1_LoginExitoso() {
        File archivoHtml = new File("src/main/resources/login_acmebank.html");
        driver.get(archivoHtml.toURI().toString());

        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("12345");
        driver.findElement(By.id("loginBtn")).click();

        String textoMensaje = driver.findElement(By.id("mensaje")).getText();
        assertEquals("Bienvenido, admin", textoMensaje);
    }
    @Test
    @Order(2)
    void escenario2_CredencialesInvalidas() {
        File archivoHtml = new File("src/main/resources/login_acmebank.html");
        driver.get(archivoHtml.toURI().toString());

        driver.findElement(By.id("username")).sendKeys("usuario_error");
        driver.findElement(By.id("password")).sendKeys("clave_error");
        driver.findElement(By.id("loginBtn")).click();

        String textoMensaje = driver.findElement(By.id("mensaje")).getText();
        assertEquals("Credenciales inválidas", textoMensaje);
    }
    @Test
    @Order(3)
    void escenario3_CamposVacios() {
        File archivoHtml = new File("src/main/resources/login_acmebank.html");
        driver.get(archivoHtml.toURI().toString());

        driver.findElement(By.id("loginBtn")).click();

        String textoMensaje = driver.findElement(By.id("mensaje")).getText();
        assertEquals("Todos los campos son obligatorios", textoMensaje);
    }
    @AfterAll
    static void cerrarSesion() {
        if (driver != null) {
            driver.quit();
        }
    }

}
