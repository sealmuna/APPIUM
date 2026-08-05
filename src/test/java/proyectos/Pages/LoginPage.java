package proyectos.Pages;

import com.automation.pages.BasePage;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class LoginPage extends BasePage {

    private final By rut = AppiumBy.accessibilityId("test-Username");
    private final By pass = AppiumBy.accessibilityId("test-Password");
    private final By btnIngresar = AppiumBy.accessibilityId("test-LOGIN");
    private final By imgMochila = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.ImageView\").instance(6)");
    private final By txtLockerOutUser = AppiumBy.androidUIAutomator("new UiSelector().text(\"locked_out_user\")");
    private final By msjLockerOutUser = AppiumBy.androidUIAutomator("new UiSelector().text(\"Sorry, this user has been locked out.\")");



    //Elemento Visible
    public WebElement rutElement() {
        return waitForElementVisible(rut);
    }
    //Elemento Visible
    public WebElement passElement() {
        return waitForElementVisible(pass);
    }

    //Escribir usuario
    public void ingresarUsuario(String usuario) {
        rutElement().sendKeys(usuario);
    }
    public void ingresarPassword(String passWord) {
        passElement().sendKeys(passWord);
    }
    //HACER CLICK
    public void clickIngresar() {
        waitForElementClickable(btnIngresar).click();
    }
    public void clickImgMochila(){
        waitForElementClickable(imgMochila).click();
    }

    //Seleccionar texto de locker_out_user "Usuario bloqueado"
    public void setTxtLockerOutUser() {
        waitForElementClickable(txtLockerOutUser).click();
    }

    //Validar mensaje de usuario bloqueado
    public void validarMsjLockerOutUser(){
        String msj = getText(msjLockerOutUser);             //Variable mensaje obtenido

        //validacion mensaje error
        Assert.assertEquals(msj, "Sorry, this user has been locked out.",
                "El texto del elemento no coincide con el esperado.");
    }
}