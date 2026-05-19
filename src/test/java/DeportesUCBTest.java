import java.util.concurrent.TimeUnit;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

/****************************************/
// Historia de Usuario: Como estudiante de ingenieria de sistemas quiero saber de las opciones que ofrece la universidad para cumplir mis 10 horas de deporte
//
// Prueba de Aceptacion / Caso de Prueba   TC:67: Verificar el acceso a la pagina informativa de Deportes y la visibilidad de las academias
//
// PASO 1. Ingresar a la pagina de la UCB  https://lpz.ucb.edu.bo/
// PASO 2. Hacer click en el boton de Vida Estudiantil
// PASO 3. Hacer click en el apartado de Deportes
//
// Resultado Esperado: Despliegue de la página informativa de deportes y confirmación de que el apartado de Academias Deportivas está visible en la pantalla.
/****************************************/

// Para ejecutar en la linea de comando: mvn clean compile test -Dtest=DeportesUCBTest

public class DeportesUCBTest {

    private WebDriver driver;
    
    @BeforeTest
    public void setDriver() throws Exception {
        String path = "C:/Users/diego/Documentos/UCB Semetre 7/Gestion de calidad/chromedriver-win64/chromedriver";
        
        System.setProperty("webdriver.chrome.driver", path);
        
        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();
        
    }
    
    @Test
    public void buscarDeportesTest() {
        
        /********** Preparacion de la prueba **********/
        
        // PASO 1. Ingresar a la pagina de la UCB
        String dzoneUrl = "https://lpz.ucb.edu.bo/";
        driver.get(dzoneUrl);
        //Espera de 3 segundos para la renderización
        try {
            TimeUnit.SECONDS.sleep(5);
        } catch(InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Página de inicio cargada.");

        /*********** Logica de la prueba ***********/
        
        // PASO 2. Hacer click en el boton de Vida Estudiantil
        WebElement btnVidaEstudiantil = driver.findElement(By.xpath("//*[@id=\"menu-item-209373\"]/a"));
        btnVidaEstudiantil.click();
        

        try {
            TimeUnit.SECONDS.sleep(2); // Espera de 2 segundos para que el menú reaccione
        } catch(InterruptedException e) {
            e.printStackTrace();
        }
        
        // PASO 3. Hacer click en el apartado de Deportes
        WebElement btnDeportes = driver.findElement(By.xpath("//*[@id=\"post-209570\"]/div/div/div/div[2]/div[1]/div[1]/div/div/div[2]/h2/a"));                                
        btnDeportes.click();

        try {
            TimeUnit.SECONDS.sleep(5); // Espera 5 segundos a que cargue la página de deportes
        } catch(InterruptedException e) {
            e.printStackTrace();
        }

        /************ Verificacion de la situacion esperada - Assert ***************/
        
        // PASO 4. Buscar el elemento específico de Academias Deportivas
        WebElement tituloAcademias = driver.findElement(By.xpath("//*[@id=\"post-208068\"]/div/div/div/div[3]/div[1]/div[1]/div/div/h2"));
        
        System.out.println("Elemento encontrado: " + tituloAcademias.getText());
        
        // Verificar que el elemento de Academias Deportivas sea visible en la pantalla
        boolean estaVisible = tituloAcademias.isDisplayed();
        Assert.assertTrue("No se encontró el elemento de Academias Deportivas en la página", estaVisible);
    }
    
    @AfterTest
    public void closeDriver() throws Exception {
        if(driver != null) {
            driver.quit();
        }
    }
}