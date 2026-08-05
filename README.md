# 📱 Swag Labs Mobile Automation - Appium + Java

Proyecto de automatización de pruebas para la aplicación **Swag Labs Mobile App** utilizando **Appium**, **Java**, **Maven** y **TestNG**, implementando el patrón de diseño **Page Object Model (POM)** para mantener una estructura organizada, reutilizable y escalable.

Este proyecto fue desarrollado como parte de una evaluación técnica para demostrar la configuración de un entorno de automatización mobile y la implementación de pruebas funcionales sobre una aplicación Android.

---

# 🚀 Tecnologías utilizadas

- Java 17
- Maven
- Appium
- UiAutomator2
- Selenium WebDriver
- Android Studio
- JUnit / TestNG
- Android SDK + Variables de entorno


---

# 📋 Requisitos previos

Antes de ejecutar el proyecto es necesario contar con:

- Java JDK 17 correctamente instalado y configurado.
- Android Studio con Android SDK y un emulador Android API 34.
- Node.js y Appium instalados.
- Driver **UIAutomator2** instalado en Appium.
- Appium Inspector.
- APK de **Swag Labs Mobile App** ubicado en la carpeta `src/test/resources/app`.

---

# 📂 Estructura del proyecto

```text
Aut_Appium/
│
├── src
│   ├── main
│   │   └── java
│   │       └── com.automation
│   │           ├── driver
│   │           │   ├── DriverContext.java
│   │           │   └── DriverFactory.java
│   │           │
│   │           └── pages
│   │               └── BasePage.java
│   │
│   └── test
│       ├── java
│       │   ├── com.automation.base
│       │   │   ├── report
│       │   │   │   └── ExtentReportManager.java
│       │   │   └── BaseTest.java
│       │   │
│       │   ├── proyectos.Pages
│       │   │   ├── LoginPage.java
│       │   │   ├── ProductsPage.java
│       │   │   ├── CartPage.java
│       │   │   └── CheckoutPage.java
│       │   │
│       │   └── tests
│       │       ├── LoginTest.java
│       │       ├── ProductsTest.java
│       │       └── PurchaseFlowTest.java
│       │
│       └── resources
│           ├── app
│           │   └── Android.SauceLabs.Mobile.Sample.app.apk
│           └── testng.xml
│
├── pom.xml
├── README.md
└── .gitignore
```

---

# 🏗 Arquitectura

El proyecto implementa el patrón **Page Object Model (POM)**, donde cada pantalla de la aplicación cuenta con una clase independiente que encapsula sus localizadores y métodos de interacción. La inicialización del driver y la configuración común de las pruebas se centralizan en la clase **BaseTest**, mientras que la creación y administración del driver se realiza mediante **DriverFactory** y **DriverContext**.

Adicionalmente, se incorpora **Extent Reports** para la generación de reportes automáticos durante la ejecución de las pruebas.

---

# ✅ Casos de prueba implementados

## Script 1 - Login exitoso y agregar producto al carrito

**Objetivo**

Validar que un usuario válido pueda iniciar sesión, agregar un producto al carrito y verificar que el producto fue agregado correctamente.

**Flujo**

- Iniciar la aplicación.
- Iniciar sesión con:
  - Usuario: `standard_user`
  - Contraseña: `secret_sauce`
- Verificar la pantalla **PRODUCTS**.
- Agregar el primer producto.
- Acceder al carrito.
- Verificar que el producto se encuentre en el carrito.

---

## Script 2 - Login inválido

**Objetivo**

Validar el comportamiento de la aplicación cuando un usuario bloqueado intenta iniciar sesión.

**Flujo**

- Iniciar la aplicación.
- Ingresar:
  - Usuario: `locked_out_user`
  - Contraseña: `secret_sauce`
- Presionar **Login**.
- Verificar el mensaje:

> **Sorry, this user has been locked out.**

---

## Script 3 - Ordenar productos por precio

**Objetivo**

Verificar que el ordenamiento de productos por precio descendente funcione correctamente.

**Flujo**

- Iniciar sesión con un usuario válido.
- Seleccionar el filtro **Price (High to Low)**.
- Obtener el primer y último precio mostrado.
- Convertir ambos valores a tipo numérico.
- Validar que el primer precio sea mayor que el último.

---

## Script 4 - Flujo completo de compra (End-to-End)

**Objetivo**

Validar el flujo completo de compra desde el inicio de sesión hasta la confirmación de la orden.

**Flujo**

- Iniciar sesión.
- Agregar un producto al carrito.
- Acceder al carrito.
- Iniciar el proceso de Checkout.
- Completar el formulario:
  - First Name: **Test**
  - Last Name: **User**
  - Zip Code: **12345**
- Continuar con la compra.
- Finalizar la orden.
- Verificar el mensaje de confirmación:

> **THANK YOU FOR YOUR ORDER**

---

# 👨‍💻 Autor

**Sebastián Almuna**