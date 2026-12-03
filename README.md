# Lou Araya Macramé — Frontend Android & Backend Distribuido

Aplicación móvil desarrollada en **Kotlin + Jetpack Compose (MVVM)** (`LouArayaMacrame`) integrada con una arquitectura de microservicios en **Spring Boot** (`eureka-server`, `ms-productos`, `api-gateway`), persistencia relacional en **MySQL (XAMPP)**, persistencia local en **Room**, consumo de una **API REST externa** mediante **Retrofit**, pruebas unitarias con cobertura en **JaCoCo** y firma de APK *release* con **Keystore (`.jks`)**.

---

## 1. Integrantes del Equipo

* `[Isabel Muñoz]`
* `[Alexander Ramírez]`
* `[Diego Clavero]`

---

## 2. Funcionalidades Principales

### Frontend Android (`LouArayaMacrame`)
* **Autenticación y roles:** flujo de bienvenida, inicio de sesión, registro y perfil diferenciando vistas/acciones para **Cliente** y **Administrador** (incluyendo validaciones y cambio de contraseña en Room).
* **Catálogo y CRUD de productos (`ms-productos` vía `api-gateway`):** consulta (`GET`), búsqueda, filtrado por categoría, creación (`POST`), edición (`PUT`) y eliminación (`DELETE`) de productos de macramé sincronizados con el backend y MySQL, con manejo de errores de red sin simular catálogo remoto cuando falla la conexión.
* **Persistencia local con Room (`LouDatabase`):** almacenamiento local de clientes, favoritos, solicitudes/cotizaciones (incluyendo aprobación o rechazo desde el panel de administrador) y lecturas de códigos QR.
* **Recursos nativos:** cámara y galería (`SelectorImagen`), escáner QR con ML Kit (`EscanerQRScreen` / `EscanerQRViewModel`) y mapa con OSMDroid (`MapaScreen` / sucursales).
* **API REST externa aislada (`ApiExternaScreen` / `ApiExternaViewModel`):** consumo independiente mediante Retrofit (`ExternalApiService` / `ExternalRetrofitInstance` / `PostExterno`) conectado en `AppNavigation.kt` (`Screen.GestionCampanas`) y `DashboardScreen`, con actualización y reintento sin interferir con el CRUD de productos ni con `Room`.
* **Pruebas unitarias y reporte JaCoCo:** pruebas unitarias (`src/test/`) con reporte HTML generado mediante la tarea `jacocoTestReport` en `app/build.gradle.kts`.

### Backend Distribuido (Spring Boot + MySQL)
* **Eureka Server (`eureka-server`):** registro y descubrimiento de servicios en el puerto `8761`.
* **Microservicio de Productos (`ms-productos`):** lógica de negocio y operaciones CRUD sobre MySQL en el puerto `8081`.
* **API Gateway (`api-gateway`):** punto de entrada unificado para el cliente móvil en el puerto `8080`.

---

## 3. Endpoints Utilizados

### API Gateway y Microservicio de Productos (Backend Local)
* **Base URL vía `adb reverse` (dispositivo físico por USB):** `http://127.0.0.1:8080/` (o `http://localhost:8080/`)
* **Eureka Dashboard:** `http://localhost:8761/`
* **Endpoints de Productos (enrutados por `api-gateway` en `8080` hacia `ms-productos` en `8081`):**
  * `GET /productos` — Listar productos
  * `GET /productos/{id}` — Obtener producto por ID
  * `POST /productos` — Crear nuevo producto
  * `PUT /productos/{id}` — Actualizar producto existente
  * `DELETE /productos/{id}` — Eliminar producto

### API REST Externa (JSONPlaceholder)
* **Base URL:** `https://jsonplaceholder.typicode.com/`
* **Endpoint consumido:**
  * `GET /posts` — Obtiene publicaciones externas para la vista **Inspiración / API Externa** (`ApiExternaScreen`).

---

## 4. Requerimientos y Reglas de la Evaluación 3 (EA3)

Este proyecto está estructurado para cumplir con los lineamientos y criterios de **EA3** (**Evaluación Parcial 4 — Encargo** y **Evaluación Parcial 5 — Defensa/Presentación**):

* **IE 3.1.1 — Interfaz, flujos y recursos nativos:** navegación en Jetpack Compose bajo MVVM, persistencia en Room, manejo de errores visibles en pantalla y recursos nativos operativos.
* **IE 3.1.2 y IE 3.1.3 — Microservicios en Spring Boot y CRUD integrado:** servicios en Spring Boot con base de datos activa conectados vía Retrofit para operaciones `GET`, `POST`, `PUT` y `DELETE` en vivo sin romper el respaldo local.
* **IE 3.1.4 — Consumo de API REST externa:** cliente Retrofit dedicado y vista en Compose mostrando datos externos sin interferir con los microservicios propios ni con `Room`.
* **IE 3.2.1 — Pruebas unitarias y cobertura:** pruebas automatizadas (`src/test/`) con objetivo de **≥ 80% de cobertura lógica** y reporte HTML de **JaCoCo**.
* **IE 3.3.1 — APK firmado (`.jks`):** llave digital `louaraya.jks`, configuración de firma y compilación del APK en variante `release` (`app-release.apk`, evitando confundirlo con `app-debug.apk`).
* **IE 3.3.2 — Gestión colaborativa, repositorio y entregas:**
  * Repositorio público de GitHub con el código de la app móvil y de los microservicios en Spring Boot, con *commits* de los integrantes.
  * Tablero de **Trello** organizado (*Por hacer*, *En curso*, *Finalizado*).
  * Entrega **grupal** y **activación individual** en **AVA** dentro del plazo establecido.
  * **Regla de plazo:** no realizar *commits* en GitHub después de la fecha y hora límite de entrega (los cambios tardíos pueden acarrear calificación mínima `1.0`).
  * **Defensa en vivo:** tener listos el entorno, los servicios, la app, las pruebas y la base de datos para demostraciones y modificaciones en tiempo real.

---

## 5. Pasos y Comandos para Ejecutar en Otro PC (Frontend + Backend + MySQL XAMPP)

### A. Configurar MySQL en XAMPP (incluyendo puerto `3307` en laboratorio)
1. Abre **XAMPP Control Panel** e inicia el módulo **MySQL**.
2. Verifica o configura el puerto de MySQL en XAMPP (por ejemplo, el puerto estándar `3306` o el puerto **`3307`** si en la máquina del laboratorio se usa `3307` para evitar conflictos con otro servicio MySQL) y asegúrate de que la propiedad del puerto/URL en la configuración del microservicio (`application.properties` / `application.yml`) coincida con dicho puerto.
3. Confirma que exista la base de datos utilizada por el microservicio de productos en MySQL.

### B. Levantar los Microservicios en Spring Boot
Abre tres terminales en la carpeta de tu proyecto backend y levanta los servicios en orden (esperando que **Eureka** inicie antes de levantar el microservicio y el API Gateway):

**Terminal 1 — Eureka Server (puerto `8761`):**
```bash
cd eureka-server
./mvnw spring-boot:run
# En Windows (CMD/PowerShell): .\mvnw.cmd spring-boot:run
```

**Terminal 2 — Microservicio de Productos (puerto `8081`):**
```bash
cd ms-productos
./mvnw spring-boot:run
# En Windows (CMD/PowerShell): .\mvnw.cmd spring-boot:run
```

**Terminal 3 — API Gateway (puerto `8080`):**
```bash
cd api-gateway
./mvnw spring-boot:run
# En Windows (CMD/PowerShell): .\mvnw.cmd spring-boot:run
```

### C. Ejecutar el Frontend Android en Celular Físico por Cable (`adb reverse`)
1. Abre la carpeta `LouArayaMacrame` en **Android Studio** y espera a que sincronice Gradle (*Sync Now*).
2. Conecta el teléfono físico por cable USB con **Depuración USB** activada y autoriza la clave RSA en el teléfono.
3. Configura la redirección de puertos con `adb reverse` para que el teléfono alcance el backend en tu PC:

```bash
# 1. Verificar que el teléfono esté conectado y autorizado
adb devices

# 2. Redirigir el puerto 8080 del teléfono hacia el puerto 8080 del PC (API Gateway)
adb reverse tcp:8080 tcp:8080

# 3. Redirigir el puerto 3307 de MySQL (XAMPP) por cable USB si aplica en el entorno
adb reverse tcp:3307 tcp:3307
```

4. Compila e instala la aplicación en el dispositivo conectado:

```bash
# Desde la raíz de LouArayaMacrame en Windows
.\gradlew.bat installDebug

# En Linux/macOS:
./gradlew installDebug
```

(También puedes ejecutar directamente desde Android Studio con el botón **Run ▶** seleccionando tu dispositivo físico).

### D. Ejecutar Pruebas Unitarias y Reporte JaCoCo
```bash
# Ejecutar pruebas unitarias debug y generar reporte HTML de cobertura
.\gradlew.bat testDebugUnitTest jacocoTestReport --rerun-tasks

# En Linux/macOS:
./gradlew testDebugUnitTest jacocoTestReport --rerun-tasks
```

Para abrir el reporte HTML en Windows:

```bash
start app\build\reports\jacoco\jacocoTestReport\html\index.html
```

---

## 6. Proceso de Creación de Llave (`.jks`), Firma del APK (`release`) y Evidencia

### Pasos para crear la llave `.jks` y firmar el APK `release` en Android Studio
1. En el menú superior de Android Studio, ve a **Build > Generate Signed App Bundle / APK...**
2. Selecciona **APK** y haz clic en **Next**.
3. En **Key store path**, haz clic en **Create new...** para generar una nueva llave `.jks` (o selecciona tu llave existente `louaraya.jks`).
4. Completa la ruta del archivo `.jks`, **Password**, **Confirm**, **Alias**, su **Password / Confirm**, validez (en años) y los datos del certificado, luego haz clic en **OK** y **Next**.
5. Elige la ruta de destino del APK, selecciona la **Build Variant** `release`, marca las firmas requeridas (**V1** y/o **V2** según corresponda) y haz clic en **Create / Finish**.
6. Ubica el ejecutable firmado `app-release.apk` generado en la carpeta de salida del módulo `app` (por ejemplo, `app/release/app-release.apk` o `app/build/outputs/apk/release/app-release.apk`).

> **Seguridad:** nunca subas contraseñas de keystore, claves privadas ni secretos en texto plano al repositorio.

### Compilar variante `release` desde consola (Gradle)
```bash
.\gradlew.bat assembleRelease
# En Linux/macOS: ./gradlew assembleRelease
```

LINK TRELLO:  https://trello.com/invite/b/6b10de19a37b92c43f205f1d/ATTI8d9966842fe73395d98062701ceec2839F07F273/louarayamacrame
