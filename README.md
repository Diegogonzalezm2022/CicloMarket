# CicloMarket — Plataforma Android de Compraventa e Intercambio

[![Run Unit Tests](https://github.com/Diegogonzalezm2022/CicloMarket/actions/workflows/test.yml/badge.svg)](https://github.com/Diegogonzalezm2022/CicloMarket/actions/workflows/test.yml)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.2.10-purple.svg)](https://kotlinlang.org/)
[![AGP](https://img.shields.io/badge/AGP-9.4.1-blue.svg)](https://developer.android.com/studio/releases/gradle-plugin)
[![Material Design 3](https://img.shields.io/badge/Material_Design-3-green.svg)](https://m3.material.io/)

Aplicación móvil nativa para Android destinada a la compraventa e intercambio de productos de segunda mano entre usuarios. La aplicación ha sido desarrollada siguiendo los principios de **Arquitectura Hexagonal (Ports & Adapters)**, **Clean Code**, las pautas de diseño **Material Design 3** y las directrices de accesibilidad **WCAG 2.1**.

---

## 🎯 Descripción y Objetivos

El objetivo principal de **CicloMarket** es ofrecer una experiencia ágil, inclusiva e intuitiva para la gestión de productos de segunda mano, negociación de ofertas de precio y mensajería en tiempo real.

### Objetivos Clave del Proyecto:
* **O1. Recorrido de compraventa completo:** Publicar, buscar, contactar, negociar y cerrar la venta dentro de la aplicación.
* **O2. Arquitectura limpia y principios SOLID:** Separación estricta de responsabilidades mediante **Arquitectura Hexagonal (Puertos y Adaptadores)** y aplicación de los principios SOLID.
* **O3. Persistencia remota e identidad en la nube (Firebase):** Integración con Firebase (Auth, Firestore, Storage) de forma totalmente asíncrona en hilos secundarios, evitando bloquear la interfaz de usuario.
* **O4. Interfaz consistente, accesible y usabilidad:** Diseño en Jetpack Compose que cumple las **8 reglas de oro de Shneiderman**, Material Design 3 y los criterios de accesibilidad WCAG 2.1 (TalkBack, áreas táctiles $\ge 48\times48\text{ dp}$ y alto contraste).
* **O5. Avisos de mensajes nuevos en segundo plano:** Sistema de notificaciones PUSH (Firebase Cloud Messaging + Cloud Functions) que alerta al usuario sobre nuevos mensajes incluso cuando la app está completamente cerrada.

---

## 👥 Autores y Reparto de Tareas

* **Pablo Campos Rico** [@PabloCamposRico](https://github.com/pabr0)
* **Diego González Moreno** [@Diegogonzalezm2022](https://github.com/Diegogonzalezm2022)

| Integrante | Aportaciones principales |
| :--- | :--- |
| **Pablo Campos Rico** | Reglas del proyecto, footer, login inicial y logout; arreglos de autenticación; productos (dominio, Mis productos, editor); Inicio y detalle; revisión y mejoras del chat (tiempo real, ofertas, fotos), favoritos, etiquetas y filtros; notificaciones con FCM, Cloud Function y patrón Observer; cierre de venta; reglas de Firestore; tema, logo y rediseño; datos de prueba. |
| **Diego González Moreno** | Estructura hexagonal inicial (release 0.0.1); integración con Firebase (Auth, Firestore, Storage); perfil de usuario con foto; fotos de producto (galería, cámara, reordenar); primera versión de favoritos y del chat; primera versión de las notificaciones y despliegue inicial de la Cloud Function. |

---

## ✨ Funcionalidades Principales

### 👤 1. Autenticación y Perfil de Usuario
- **Acceso Flexible:** Inicio de sesión y registro de usuarios mediante Email y Contraseña.
- **Gestión de Perfil:** Edición de avatar (galería o captura con cámara), nombre, teléfono y descripción.
- **Seguridad:** Cierre de sesión y eliminación de cuenta con confirmación mediante reautenticación.

### 🛍️ 2. Catálogo General (Home)
- **Secciones Inteligentes:** Novedades y productos destacados por menos de 10 €.
- **Filtros por Categoría (`ProductTag`):** Electrónica, Moda, Deportes, Hogar, Vehículos, etc.
- **Búsqueda en Tiempo Real:** Búsqueda insensible a tildes y mayúsculas/minúsculas.
- **Regla de Negocio:** Exclusión automática de productos propios y productos vendidos en la vista principal.

### 📝 3. Publicación y Edición de Productos
- **Soporte Multi-Imagen:** Selección múltiple desde Galería o captura con Cámara.
- **Drag & Drop Interactivo:** Reordenamiento mediante gesto de arrastrar y soltar con auto-scroll continuo de margen.
- **Imagen Principal:** Asignación automática de la portada (`⭐ Principal`) al elemento situado en la primera posición (`#1`).
- **Control de Precios:** Almacenamiento en céntimos (`Long`) para evitar errores de precisión flotante.

### ❤️ 4. Sección de Favoritos
- **Marcado Rápido:** Botón con icono de corazón (❤️/🤍) en la vista detallada de producto.
- **Pestaña Dedicada:** Vista organizada de productos guardados con opción de eliminación en tiempo real.

### 💬 5. Mensajería en Tiempo Real y Ofertas
- **Chats Únicos por Producto:** Conversación independiente para cada conjunto `(Producto, Comprador, Vendedor)`.
- **Organización por Pestañas:** Secciones diferenciadas para **"Comprando"** y **"Vendiendo"**.
- **Ofertas de Precio:** Envío de ofertas de negociación con capacidad para **Aceptar** o **Rechazar**.
- **Diseño Adaptativo:** Burbujas de mensaje con ancho dinámico según la longitud del texto.

### 🔔 6. Notificaciones Push en Segundo Plano
- **Integración con FCM:** Emisión de notificaciones locales y notificaciones PUSH a través de **Firebase Cloud Functions** en la nube de Google (`europe-west1`).
- **Contexto de Producto:** Notificaciones emergentes personalizadas que incluyen el título del producto asociado.

---

## 📱 Capturas de Pantalla

| Catálogo General (Home) | Detalle del Producto | Editor (Formulario) | Editor (Drag & Drop) |
| :---: | :---: | :---: | :---: |
| ![Home](docs/screenshots/home.png) | ![Detalle](docs/screenshots/productView.png) | ![Editor Formulario](docs/screenshots/editor1.png) | ![Editor Drag Drop](docs/screenshots/editor2.png) |

| Mis Productos (Vendedor) | Conversación de Chat | Perfil de Usuario | Edición de Perfil |
| :---: | :---: | :---: | :---: |
| ![Mis Productos](docs/screenshots/sellingProducts.png) | ![Conversación](docs/screenshots/conversation.png) | ![Perfil](docs/screenshots/profile.png) | ![Edición Perfil](docs/screenshots/editProfile.png) |

---

## 🛠️ Tecnologías, Dependencias y Versiones

### Entorno y Herramientas:
* **Versión de la App:** `1.0` (versionCode `1`)
* **JDK:** Java 17 / Java 21 (Temurin / OpenJDK)
* **Kotlin:** `2.2.10`
* **Android Gradle Plugin (AGP):** `9.4.1`
* **Android SDK:** `compileSdk 37`, `minSdk 29`, `targetSdk 37`
* **Gradle:** `9.6.0`

### Bibliotecas Principales:
* **UI & Diseño:** Jetpack Compose (BOM `2025.12.00`), Material Design 3, Activity Compose `1.13.0`
* **Navegación:** `material3-adaptive-navigation-suite`
* **Backend & Servicios:** Firebase SDK (BOM `33.8.0` / `35.2.0`):
  * `firebase-auth`
  * `firebase-firestore`
  * `firebase-storage`
  * `firebase-messaging` (FCM)
* **Cloud Infrastructure:** Firebase Cloud Functions (Node.js 18/22, `firebase-functions v1/v2`, `firebase-admin`)
* **Testing:**
  * JUnit `4.13.2`
  * Kotlinx Coroutines Test `1.10.1`
  * GitHub Actions CI (`.github/workflows/test.yml`)

---

## 🏛️ Resumen de la Arquitectura

El proyecto está estructurado estrictamente según la **Arquitectura Hexagonal (Puertos y Adaptadores)**:

```
app/src/main/java/com/ulpgc/ciclomarket/
├── domain/                    # CAPA DE DOMINIO (Reglas de negocio puras)
│   ├── model/                 # Entidades: Product, Chat, ChatMessage, UserProfile, etc.
│   └── ports/
│       ├── input/             # Puertos de Entrada (Interfaces de Casos de Uso)
│       └── output/            # Puertos de Salida (Interfaces de Persistencia / Autenticación)
├── application/               # CAPA DE APLICACIÓN (Casos de uso desacoplados)
│   └── usecase/               # CreateProductUseCase, SendMessageUseCase, GetFavoritesUseCase, etc.
├── adapters/                  # CAPA DE ADAPTADORES (Infraestructura y Marcos de trabajo)
│   ├── primary/               # Adaptadores Primarios
│   │   └── ui/                # Pantallas Compose, ViewModels y Componentes Reutilizables
│   └── secondary/             # Adaptadores Secundarios
│       ├── network/firebase/  # Firestore, FirebaseAuth, FirebaseStorage, FCM, Cloud Functions
│       └── persistence/mock/  # Repositorios en Memoria para pruebas aisladas
└── config/                    # ENSAMBLADO (Composition Root)
    └── AppDependencyContainer.kt # Inyección de dependencias manual
```

---

## ⚙️ Configuración, Compilación y Ejecución

### Requisitos Previos:
1. **Android Studio:** Android Studio 2026.2.1 (o superior) con Android SDK 37 y SDK Build-Tools instalados.
2. **Dispositivo/Emulador:** Dispositivo físico o emulador Android corriendo Android 10.0 (API 29) o superior.

### Pasos para Reproducir el Proyecto:

1. **Clonar el Repositorio:**
   ```bash
   git clone https://github.com/Diegogonzalezm2022/CicloMarket.git
   cd CicloMarket
   ```

2. **Configuración de Firebase (`google-services.json`):**
   - Asegúrate de colocar tu archivo `google-services.json` dentro de la carpeta `app/`:
     `CicloMarket/app/google-services.json`

3. **Instalación del APK Precompilado o Compilación:**
   - **APK Precompilado:** Puedes instalar directamente la aplicación en tu dispositivo o emulador utilizando el ejecutable incluido en el repositorio:
     `app/CicloMarket.apk`
   - **Compilación manual desde código fuente:**
     - **En Windows (PowerShell):**
       ```powershell
       ./gradlew assembleDebug
       ```
     - **En macOS / Linux:**
       ```bash
       ./gradlew assembleDebug
       ```
     - El APK resultante se ubicará en `app/build/outputs/apk/debug/app-debug.apk`.

4. **Ejecución de Pruebas Unitarias:**
   ```powershell
   ./gradlew testDebugUnitTest
   ```

5. **Despliegue de Cloud Functions (Opcional):**
   ```bash
   cd functions
   npm install
   firebase deploy --only functions
   ```

---

## 🧪 Integración Continua (CI/CD)

El proyecto cuenta con un workflow automatizado en **GitHub Actions** ([.github/workflows/test.yml](.github/workflows/test.yml)) que ejecuta automáticamente la suite completa de **39 pruebas unitarias** ante cada `push` o `pull_request` enviado a las ramas `main`, `develop` y `master`.
