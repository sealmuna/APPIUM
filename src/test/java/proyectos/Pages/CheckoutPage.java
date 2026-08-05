package proyectos.Pages;

import com.automation.pages.BasePage;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class CheckoutPage extends BasePage {
    private final By txtNombre = AppiumBy.androidUIAutomator("new UiSelector().text(\"First Name\")");
    private final By txtApellido = AppiumBy.androidUIAutomator("new UiSelector().text(\"Last Name\")");
    private final By txtCodigoPostal = AppiumBy.androidUIAutomator("new UiSelector().text(\"Zip/Postal Code\")");
    private final By btnContinuar = AppiumBy.androidUIAutomator("new UiSelector().text(\"CONTINUE\")");
    private final By txtTotal = AppiumBy.androidUIAutomator("new UiSelector().text(\"Total: $32.39\")");
    private final By btnFinalizar = AppiumBy.androidUIAutomator("new UiSelector().text(\"FINISH\")");
    private final By msjFinal = AppiumBy.androidUIAutomator("new UiSelector().text(\"THANK YOU FOR YOU ORDER\")");


    public WebElement nombreElement() {
        return waitForElementVisible(txtNombre);
    }

    public WebElement apellidoElement() {
        return waitForElementVisible(txtApellido);
    }

    public WebElement codigoPostalElement() {
        return waitForElementVisible(txtCodigoPostal);
    }

    public void ingresarNombre(String nombre) {
        nombreElement().sendKeys(nombre);
    }

    public void ingresarApellido(String apellido) {
        apellidoElement().sendKeys(apellido);
    }

    public void ingresarCodigoPostal(String codigoPostal) {
        codigoPostalElement().sendKeys(codigoPostal);
    }

    public void clickContinuar(){
        waitForElementClickable(btnContinuar).click();
    }

    public  void validarTotal(){
        String precio = getText(txtTotal);             //Variable mensaje obtenido

        //validacion precio total
        Assert.assertEquals(precio, "Total: $32.39",
                "El precio total no es el correcto.");
    }

    public void clickFinalizar(){
        waitForElementClickable(btnFinalizar).click();
    }

    public void validarMsjFinal(){
        String msj = getText(msjFinal);             //Variable mensaje obtenido

        //validacion producto carrito
        Assert.assertEquals(msj, "THANK YOU FOR YOU ORDER",
                "El mensaje no ha sido el correcto.");
    }
}
