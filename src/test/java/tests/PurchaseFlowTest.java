package tests;

import com.automation.pages.BasePage;
import proyectos.Pages.CartPage;
import proyectos.Pages.CheckoutPage;
import proyectos.Pages.LoginPage;
import com.automation.base.BaseTest;
import com.automation.base.report.ExtentReportManager;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import org.testng.annotations.Test;
import proyectos.Pages.ProductsPage;

public class PurchaseFlowTest extends BaseTest {

    @Test
    public void flujoCompletoCompra() {
        //Crear reporte
        ExtentTest test = ExtentReportManager.getReport().createTest("Flujo completo E2E");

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

        //Scroll abajo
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

        //Paso 8 validar producto en carrito
        cartPage.validarProductoCarrito();
        test.pass("Paso 8: Validar producto en carrito", MediaEntityBuilder.createScreenCaptureFromPath(tomarCaptura("08_Validar_producto_carrito")).build());

        //Paso 9 realizar click en checkout
        cartPage.clickCheckOut();
        test.pass("Paso 9: Realizar click en checkout", MediaEntityBuilder.createScreenCaptureFromPath(tomarCaptura("09_Realizar_click_checkout")).build());

        //Checkout
        CheckoutPage checkoutPage = new CheckoutPage();

        //Paso 10 ingresar nombre en checkout
        checkoutPage.ingresarNombre("sebastian");
        test.pass("Paso 10: Ingresar nombre en checkout", MediaEntityBuilder.createScreenCaptureFromPath(tomarCaptura("10_Ingresar_nombre_checkout")).build());

        //Paso 11 ingresar apellido en checkout
        checkoutPage.ingresarApellido("almuna");
        test.pass("Paso 11: Ingresar apellido en checkout", MediaEntityBuilder.createScreenCaptureFromPath(tomarCaptura("11_Ingresar_apellido_checkout")).build());

        //Paso 12 ingresar codigo postal
        checkoutPage.ingresarCodigoPostal("8150000");
        test.pass("Paso 12: Ingresar codigo postal en checkout", MediaEntityBuilder.createScreenCaptureFromPath(tomarCaptura("12_Ingresar_codigo_postal_checkout")).build());

        //Paso 13 realizar click en continuar checkout
        checkoutPage.clickContinuar();
        test.pass("Paso 13: Realizar click en continuar checkout", MediaEntityBuilder.createScreenCaptureFromPath(tomarCaptura("13_Realizar_click_continuar_checkout")).build());

        //Scroll abajo
        BasePage.scrollDown(400);

        //Paso 14 validar total checkout
        checkoutPage.validarTotal();
        test.pass("Paso 14: Validar precio total checkout", MediaEntityBuilder.createScreenCaptureFromPath(tomarCaptura("14_Validar_precio_total_checkout")).build());

        //Scroll abajo
        BasePage.scrollDown(400);

        //Paso 15 realizar click en finalizar checkout
        checkoutPage.clickFinalizar();
        test.pass("Paso 15: Realizar click en finalizar checkout", MediaEntityBuilder.createScreenCaptureFromPath(tomarCaptura("15_Realizar_click_finalizar_checkout")).build());

        //Paso 16 validar mensaje agradecimiento de compra
        checkoutPage.validarMsjFinal();
        test.pass("Paso 16: Validar mensaje agradecimiento por la compra", MediaEntityBuilder.createScreenCaptureFromPath(tomarCaptura("16_Validar_mensaje_agradecimiento_compra")).build());

        //Cierra reporte
        ExtentReportManager.getReport().flush();
    }
}
