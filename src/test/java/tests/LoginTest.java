package tests;

import com.automation.pages.BasePage;
import proyectos.Pages.CartPage;
import proyectos.Pages.LoginPage;
import com.automation.base.BaseTest;
import com.automation.base.report.ExtentReportManager;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import org.testng.annotations.Test;
import proyectos.Pages.ProductsPage;

public class LoginTest extends BaseTest {

    @Test
    public void loginExitosoAgregarCarrito() {
        //Crear reporte
        ExtentTest test = ExtentReportManager.getReport().createTest("Login exitoso + Agregar producto al carrito");

        //Login
        LoginPage loginPage = new LoginPage();

        //Paso 1 abrir app
        test.info("Paso 1: La app abrió correctamente", MediaEntityBuilder.createScreenCaptureFromPath(tomarCaptura("01_app_abierta")).build());

        //Paso 2  ingresar usuario
        loginPage.ingresarUsuario("standard_user");
        test.pass("Paso 2: Usuario ingresado correctamente", MediaEntityBuilder.createScreenCaptureFromPath(tomarCaptura("02_usuario_ingresado")).build());

        //Paso 3 ingresar password
        loginPage.ingresarPassword("secret_sauce");
        test.pass("Paso 3: Password ingresada correctamente", MediaEntityBuilder.createScreenCaptureFromPath(tomarCaptura("03_password_ingresado")).build());

        //Paso 4 realizar login
        loginPage.clickIngresar();
        test.pass("Paso 4: Botón login presionado correctamente", MediaEntityBuilder.createScreenCaptureFromPath(tomarCaptura("04_login_presionado")).build());

        //Paso 5 validar pantalla home seleccionando un producto
        loginPage.clickImgMochila();
        test.pass("Paso 5: Validar pantalla Home seleccionando un producto", MediaEntityBuilder.createScreenCaptureFromPath(tomarCaptura("05_Home_visible_seleccion_producto")).build());

        //realizar scroll
        BasePage.scrollDown(400);

        //Productos
        ProductsPage productsPage = new ProductsPage();

        //Paso 6 agregar producto al carrito
        productsPage.agregarAlCarrito();
        test.pass("Paso 6: Agregar producto al carrito", MediaEntityBuilder.createScreenCaptureFromPath(tomarCaptura("06_Agregar_producto_carrito")).build());

        //Paso 7 ir al carrito
        productsPage.irCarrito();
        test.pass("Paso 7: Ir al carrito", MediaEntityBuilder.createScreenCaptureFromPath(tomarCaptura("07_Ir_carrito")).build());

        //Carrito
        CartPage cartPage = new CartPage();

        //Paso 8 Validar producto en carrito
        cartPage.validarProductoCarrito();
        test.pass("Paso 8: Validar producto en carrito", MediaEntityBuilder.createScreenCaptureFromPath(tomarCaptura("08_Validar_producto_carrito")).build());

        //Cierra reporte
        ExtentReportManager.getReport().flush();
    }

    @Test
    public void loginInvalido(){
        //Crear reporte
        ExtentTest test = ExtentReportManager.getReport().createTest("Login inválido");

        //Login
        LoginPage loginPage = new LoginPage();

        //Paso 1 abrir app
        test.info("Paso 1: La app abrió correctamente", MediaEntityBuilder.createScreenCaptureFromPath(tomarCaptura("01_app_abierta")).build());

        //Paso 2 seleccionar usuario bloqueado
        loginPage.setTxtLockerOutUser();
        test.info("Paso 2: Seleccionar usuario bloqueado", MediaEntityBuilder.createScreenCaptureFromPath(tomarCaptura("02_sel_locker_out_user")).build());

        //Paso 3 dar click en boton Login
        loginPage.clickIngresar();
        test.pass("Paso 3: Botón login presionado correctamente", MediaEntityBuilder.createScreenCaptureFromPath(tomarCaptura("03_login_presionado")).build());

        //Paso 4 validar mensaje de usuario bloqueado
        loginPage.validarMsjLockerOutUser();
        test.pass("Paso 4: Validar mensaje de usuario bloqueado OK", MediaEntityBuilder.createScreenCaptureFromPath(tomarCaptura("04_msj_error_ok")).build());

        //Cierra reporte
        ExtentReportManager.getReport().flush();
    }
}