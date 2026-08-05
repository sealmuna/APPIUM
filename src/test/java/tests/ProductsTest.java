package tests;

import com.automation.pages.BasePage;
import proyectos.Pages.LoginPage;
import com.automation.base.BaseTest;
import com.automation.base.report.ExtentReportManager;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import org.testng.annotations.Test;
import proyectos.Pages.ProductsPage;

public class ProductsTest extends BaseTest {

    @Test
    public void ordenarPrecioMayorMenor(){
        //Crear reporte
        ExtentTest test = ExtentReportManager.getReport().createTest("Ordenar productos de mayour a menor precio");

        //login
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

        //Productos
        ProductsPage productsPage = new ProductsPage();

        //Paso 5 Seleccionar icono filtro
        productsPage.clickFlitro();
        test.pass("Paso 5: Seleccionar icono filtros", MediaEntityBuilder.createScreenCaptureFromPath(tomarCaptura("05_seleccionar_filtro")).build());

        //Paso 6 Seleccionar filtro mayor a menor precio
        productsPage.clickMayorAMenor();
        test.pass("Paso 6: Seleccionar filtro orden mayor a menor precio", MediaEntityBuilder.createScreenCaptureFromPath(tomarCaptura("06_seleccionar_orden_mayor_menor_precio")).build());

        //Capturar primer precio
        //Paso 7 Mostrar primer precio
        productsPage.capturarPrimerPrecio();
        test.pass("Paso 7: Mostrar primer precio", MediaEntityBuilder.createScreenCaptureFromPath(tomarCaptura("07_mostrar_primer_precio")).build());

        //realizar scroll
        BasePage.scrollDown(1600);

        //Capturar ultimo precio
        //Paso 8 Mostrar primer precio
        productsPage.capturarUltimoPrecio();
        test.pass("Paso 8: Mostrar ultimo precio", MediaEntityBuilder.createScreenCaptureFromPath(tomarCaptura("08_mostrar_ultimo_precio")).build());

        //Paso 9 Validar primer precio es mayor al ultimo
        productsPage.validarPrecioMayorQueMenor();
        test.pass("Paso 9: Validar primer precio es mayor al último precio", MediaEntityBuilder.createScreenCaptureFromPath(tomarCaptura("09_validar_primer_precio_mayor")).build());


        //Cierra reporte
        ExtentReportManager.getReport().flush();

    }
}
