# InventarioApp | Android CRUD Demo

[![Android Studio Shield](https://img.shields.io/badge/Android_Studio-3DDC84?style=for-the-badge&logo=android-studio&logoColor=white)](https://developer.android.com/studio)
[![Kotlin Shield](https://img.shields.io/badge/Kotlin-0095D5?&style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Jetpack Compose Shield](https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=google&logoColor=white)](https://developer.android.com/jetpack/compose)
[![Room Shield](https://img.shields.io/badge/Room-DB-orange?style=for-the-badge&logo=android&logoColor=white)](https://developer.android.com/topic/libraries/architecture/room)
[![Retrofit Shield](https://img.shields.io/badge/Retrofit-API-blue?style=for-the-badge&logo=android&logoColor=white)](https://square.github.io/retrofit/)

---

## Descripción del Proyecto

**InventarioApp** es una aplicación de demostración para Android desarrollada en **Kotlin** que ilustra la implementación de operaciones **CRUD (Crear, Leer, Actualizar, Eliminar)** utilizando dos enfoques principales en un entorno de arquitectura moderna:

1.  **Almacenamiento Local (Room):** Manejo de inventario persistente utilizando la base de datos local **Room** (SQLite de Android).
2.  **Almacenamiento Remoto (Retrofit):** Conexión y gestión de inventario a traves de una **API REST** externa utilizando la librería **Retrofit**.

El proyecto utiliza **Navigation Component** para manejar la navegación entre las dos secciones (Room y Retrofit), ofreciendo una experiencia de usuario limpia y con un claro contraste en la gestión de datos.

---

## Tecnologías Clave

* **Lenguaje:** Kotlin
* **IDE:** Android Studio
* **Persistencia Local:** Room (SQLite)
* **Conectividad API:** Retrofit
* **Arquitectura:** ViewModel, Repository
* **Navegación:** Navigation Component

---

## Instrucciones de Ejecución Local

Sigue estos pasos para levantar y ejecutar el proyecto en tu máquina local o en un emulador:

### Requisitos Previos

* **Android Studio**
* **SDK de Android**
* Conexión a internet para las dependencias de Gradle y la sección de Retrofit.

### 1. Clonar el Repositorio

Abre tu terminal o Git Bash y clona el proyecto:

```bash
git clone <URL_DE_ESTE_REPOSITORIO>
cd InventarioApp
```

### 2. Abrir en Android Studio

1.  Abre **Android Studio**.
2.  Selecciona **File** \> **Open** y navega hasta la carpeta `InventarioApp`.
3.  Espera a que **Gradle** sincronice y descargue todas las dependencias necesarias.

### 3. Ejecutar la Aplicación

1.  Selecciona un **dispositivo de destino** (emulador o dispositivo físico) desde el menú de la barra de herramientas.
2.  Haz clic en el botón **Run**.
3.  La aplicación se instalará y se iniciará.

> **Nota:** La sección **Retrofit** está configurada para conectarse a un endpoint de prueba:
> `https://evaluacion-6-341597259134.europe-west1.run.app/rafael/`
> Si el servidor remoto no está disponible, la funcionalidad de la pestaña "Retrofit" fallará con un mensaje de error.

-----

## Cómo Probar la Aplicación

La aplicación se divide en dos módulos principales accesibles mediante el `BottomNavigationView`:

### 1. Pruebas de Room (Base de Datos Local)

Esta sección utiliza la implementación de **Room** para la persistencia local. Los datos guardados aquí son persistentes en el dispositivo, incluso si se cierra la aplicación (pero se pierden si se desinstala).

  * **Crear:** Ingresa datos en los campos superiores y pulsa **"GUARDAR PRODUCTO"**.
  * **Leer:** Los productos creados aparecen inmediatamente en la lista inferior (`RecyclerView`).
  * **Modificar:** Haz clic en el botón **"Modificar"** en un ítem de la lista, actualiza los campos y pulsa **"Guardar Cambios"**.
  * **Eliminar:** Haz clic en el botón **"Eliminar"** en un ítem, y confirma la acción en el `AlertDialog`.

### 2. Pruebas de Retrofit (API Remota) 🌐

Esta sección interactúa con el servicio REST externo.

  * **Verificar Conexión:** Usa el botón flotante **`FAB`** (ícono de nube) para realizar un **Health Check** a la API. Debería mostrar un mensaje de estado (`API STATUS: ok`).
  * **Crear:** Ingresa datos y pulsa **"GUARDAR PRODUCTO"**. La app primero obtiene el `next_id` de la API y luego envía el producto para su creación.
  * **Leer:** Los productos cargados aparecen en la lista. Se usa un `ProgressBar` mientras se esperan los datos de la red.
  * **Modificar/Eliminar:** Funcionan de manera similar a la sección de Room, pero envían peticiones `PUT` y `DELETE` al endpoint remoto.

-----

## Generación para Producción (APK/AAB)

Para generar el archivo final que se puede publicar en Google Play Store (AAB) o distribuir directamente (APK), sigue estos pasos:

### 1. Generar un APK (Debug)

Este es el método más rápido para generar un archivo instalable para pruebas internas.

1.  Ve a **Build** \> **Build Bundles / APK(s)** \> **Build APK(s)**.
2.  Android Studio compilará el proyecto y generará el archivo **`app-debug.apk`**.
3.  Un mensaje emergente indicará la finalización. Haz clic en **Locate** para encontrar el archivo en la carpeta `app/build/outputs/apk/debug/`.

### 2. Generar un AAB (Android App Bundle) para Producción (Firmado)

El formato **AAB** es el recomendado por Google para publicar en la Play Store. Requiere que la aplicación esté firmada con una clave.

#### 2.1. Configuración de la Clave de Firma (Keystore)

Si no tienes un archivo `keystore` configurado, debes crearlo:

1.  Ve a **Build** \> **Generate Signed Bundle / APK...**
2.  Selecciona **Android App Bundle** y haz clic en **Next**.
3.  En la ventana "Key store path", haz clic en **Create new...**.
4.  Rellena todos los campos (Path, Contraseña de Keystore, Contraseña de Clave, Alias, Nombres de Certificado) y haz clic en **OK**.
5.  Mantén el archivo `.jks` (Keystore) y sus contraseñas seguros.

#### 2.2. Generación del AAB

1.  Ve a **Build** \> **Generate Signed Bundle / APK...**
2.  Selecciona **Android App Bundle** y haz clic en **Next**.
3.  Asegúrate de que el **Key store path**, el **Key alias** y ambas **contraseñas** sean correctos.
4.  Haz clic en **Next**.
5.  Selecciona el **Build variant** como **`release`**.
6.  Marca al menos el esquema de firma **`V1`** y **`V2`**.
7.  Haz clic en **Finish**.

Android Studio compilará el proyecto y generará el archivo **`.aab`** en la carpeta `app/release/`. Este archivo está listo para ser subido a Google Play Console.