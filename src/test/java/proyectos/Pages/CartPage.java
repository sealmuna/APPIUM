package proyectos.Pages;

import com.automation.pages.BasePage;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.testng.Assert;

public class CartPage extends BasePage {
    private final By txtMochila = AppiumBy.androidUIAutomator("new UiSelector().text(\"Sauce Labs Backpack\")");
    private final By btnCheckOut = AppiumBy.androidUIAutomator("new UiSelector().text(\"CHECKOUT\")");



    public void validarProductoCarrito(){
        String prod = getText(txtMochila);             //Variable mensaje obtenido

        //validacion producto carrito
        Assert.assertEquals(prod, "Sauce Labs Backpack",
                "El producto no se ha agregado al carrito.");
    }


    public void clickCheckOut(){
        waitForElementClickable(btnCheckOut).click();
    }
}
