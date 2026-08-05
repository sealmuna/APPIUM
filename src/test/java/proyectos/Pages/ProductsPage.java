package proyectos.Pages;

import com.automation.pages.BasePage;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class ProductsPage extends BasePage {

    private final By imgMochila = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.ImageView\").instance(6)");
    private final By btnAgregarCarrito = AppiumBy.androidUIAutomator("new UiSelector().description(\"test-ADD TO CART\")");
    private final By btnCarrito = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.view.ViewGroup\").instance(13)");
    private final By filtro = By.xpath("//android.view.ViewGroup[@content-desc=\"test-Modal Selector Button\"]/android.view.ViewGroup/android.view.ViewGroup/android.widget.ImageView");
    private final By highToLow = AppiumBy.androidUIAutomator("new UiSelector().text(\"Price (high to low)\")");
    private final By primerPrecio = AppiumBy.androidUIAutomator("new UiSelector().text(\"$49.99\")");
    private final By ultimoPrecio = AppiumBy.androidUIAutomator("new UiSelector().text(\"$7.99\")");

    private String precioMayor = "";
    private String precioMenor = "";

    //Seleccionar mochila
    public void clickImgMochila(){
        waitForElementClickable(imgMochila).click();
    }

    //Agregar producto al carrito
    public void agregarAlCarrito(){
        waitForElementClickable(btnAgregarCarrito).click();
    }

    //Ir al carrito
    public void irCarrito(){
        waitForElementClickable(btnCarrito).click();
    }

    //Seleccionar filtros
    public void clickFlitro() {
        waitForElementClickable(filtro).click();
    }

    //Seleccionar filtro de mayor a menor precio
    public void clickMayorAMenor() {
        waitForElementClickable(highToLow).click();
    }

    //Capturar precio Mayor
    public void capturarPrimerPrecio() {
        precioMayor = getText(primerPrecio);
        System.out.println(precioMayor);
    }

    //Capturar precio Menor
    public void capturarUltimoPrecio() {
        precioMenor = getText(ultimoPrecio);
        System.out.println(precioMenor);
    }

    public void validarPrecioMayorQueMenor() {
        // Eliminar el símbolo $ y convertir a double
        double valorMayor = Double.parseDouble(precioMayor.replace("$", ""));
        double valorMenor = Double.parseDouble(precioMenor.replace("$", ""));

        // Mostrar en consola
        System.out.println("Valor mayor: " + valorMayor);
        System.out.println("Valor menor: " + valorMenor);

        // Validar con Assert
        Assert.assertTrue(valorMayor > valorMenor,
                "El precio mayor no es mayor que el precio menor.");
    }


}
