# EducateMultiplataforma

Aplicación académica multiplataforma desarrollada con **Kotlin Multiplatform (KMP)** y **Compose Multiplatform** como proyecto universitario de Programación Móvil Multiplataforma.

## Descripción

EducateMultiplataforma es una aplicación de gestión académica que permite a los estudiantes registrar y consultar su asistencia a clases, gestionar pagos universitarios, consultar noticias educativas desde una API externa (GNews API), y visualizar estadísticas académicas con gráficos. La aplicación se ejecuta en **Android** y **Web (WASM)** con una base de código compartida.

## Arquitectura

```
Clean Architecture + MVVM + Modularización
```

### Capas

- **Data**: Implementaciones de repositorios, drivers de base de datos (SQLDelight), API remota con Ktor Client, DTOs
- **Domain**: Modelos, interfaces de repositorios, casos de uso (Use Cases)
- **Presentation**: ViewModels, pantallas Compose, tema Material3
- **DI**: Módulos de Koin para inyección de dependencias
- **Navigation**: Navegación compartida con StateFlow
- **Util**: NetworkMonitor para detección de conectividad

### Modularización

```
EducateMultiplataforma/
├── shared/                # Código compartido KMP
├── androidApp/            # Aplicación Android
└── webApp/                # Aplicación Web (Compose WASM)
```

## Tecnologías

| Tecnología | Propósito |
|---|---|
| **Kotlin Multiplatform** | Código compartido Android + Web |
| **Compose Multiplatform** | UI declarativa multiplataforma |
| **SQLDelight** | Persistencia local con SQLite |
| **Koin** | Inyección de dependencias |
| **Coroutines + StateFlow** | Concurrencia y reactividad |
| **Kotlin Serialization** | Serialización JSON |
| **Ktor Client** | Cliente HTTP multiplataforma para API REST |
| **GNews API** | API externa de noticias |
| **Material 3** | Diseño de interfaz de usuario |
| **Navigation Manager** | Navegación personalizada con StateFlow |
| **Compose Canvas** | Gráficos estadísticos personalizados |

## Funcionalidades Implementadas

### Pantallas (9)
1. **SplashScreen** - Logo, carga inicial de 2 segundos
2. **LoginScreen** - Inicio de sesión con validación local
3. **DashboardScreen** - Panel principal con indicadores y tarjetas
4. **AsistenciaScreen** - Registro y consulta de asistencia
5. **PagosScreen** - Gestión de pagos
6. **AdminScreen** - Panel administrativo con estadísticas
7. **PerfilScreen** - Edición de perfil de usuario
8. **NoticiasScreen** - Noticias de 4 categorías vía API REST
9. **AcercaDeScreen** - Créditos e información de la app

### Funcionalidades Adicionales
- **Consumo de API REST Externa** (GNews API) con Ktor Client y 4 categorías
- **Estrategia Offline-First** con detección de conectividad y caché local
- **Monitor de Conectividad** (NetworkMonitor) con indicador visual en Dashboard
- **Dashboard Estadístico** con gráficos Canvas (asistencia, pagos, noticias)
- **Persistencia SQLDelight** con tablas para Usuarios, Asistencias, Pagos y Noticias
- **Inyección de Dependencias** con Koin (expect/actual para plataforma)
- **Navegación Compartida** con StateFlow
- **Tema Material 3** con colores institucionales
- **Soporte Android y Web (WASM)**

## Configuración

### Requisitos

- Android Studio Iguana (2023.2.1+) o IntelliJ IDEA
- JDK 17+
- Gradle 8.x
- API Key de GNews (opcional, funciona con datos mock)

### Versiones

- Kotlin: 2.1.10
- Compose Multiplatform: 1.7.3
- AGP: 8.7.3
- SQLDelight: 2.0.2
- Koin: 3.5.6
- Ktor: 2.3.12
- Min SDK: 24
- Target SDK: 35
- Compile SDK: 35

### API de Noticias

Para obtener noticias reales, configurar una API key de GNews en:

```
shared/src/commonMain/kotlin/.../data/remote/ApiConfig.kt
```

```kotlin
const val GNEWS_API_KEY = "TU_API_KEY_AQUI"
```

Registrarse en https://gnews.io para obtener una API key gratuita (100 requests/día).

Sin API key, la aplicación usa datos mock para demostración.

### Instalación

```bash
# Clonar el repositorio
git clone https://github.com/tu-usuario/EducateMultiplataforma.git

# Abrir en Android Studio
# File > Open > Seleccionar carpeta EducateMultiplataforma

# Sincronizar Gradle
# Esperar a que las dependencias se descarguen

# Ejecutar en Android
# Seleccionar androidApp > Run

# Ejecutar en Web (WASM)
# Seleccionar webApp > Run con configuración WasmJs
```

## Estructura del Proyecto

```
EducateMultiplataforma/
├── build.gradle.kts                          # Build raíz
├── settings.gradle.kts                       # Configuración de módulos
├── gradle.properties                         # Propiedades de Gradle
├── gradle/
│   ├── libs.versions.toml                    # Catálogo de versiones
│   └── wrapper/
├── shared/
│   ├── build.gradle.kts                      # Build del módulo compartido
│   └── src/
│       ├── commonMain/
│       │   ├── kotlin/com/example/educatemultiplataforma/
│       │   │   ├── App.kt                    # Punto de entrada Compose
│       │   │   ├── Platform.kt              # openInBrowser expect
│       │   │   ├── PlatformContext.kt        # Contexto multiplataforma
│       │   │   ├── data/
│       │   │   │   ├── remote/              # Ktor, GNews API, DTOs
│       │   │   │   └── repository/           # InMemory repositories
│       │   │   ├── domain/
│       │   │   │   ├── model/                # Article, Usuario, etc.
│       │   │   │   ├── repository/           # Interfaces
│       │   │   │   └── usecase/              # Casos de uso
│       │   │   ├── presentation/
│       │   │   │   ├── screens/              # 9 pantallas Compose
│       │   │   │   ├── theme/                # Material3
│       │   │   │   └── viewmodel/            # 7 ViewModels
│       │   │   ├── navigation/               # Screen, NavGraph, NavManager
│       │   │   ├── di/                       # Módulos Koin
│       │   │   └── util/                     # NetworkMonitor
│       │   └── sqldelight/                   # Esquema SQLDelight
│       ├── androidMain/                      # OkHttp, SQLDelight, NetworkMonitor
│       ├── jsMain/                           # Ktor JS, NetworkMonitor
│       └── wasmJsMain/                       # Ktor JS, NetworkMonitor
├── androidApp/
│   ├── build.gradle.kts                      # Build Android
│   └── src/main/
│       ├── AndroidManifest.xml               # Permisos INTERNET + NETWORK_STATE
│       └── kotlin/.../MainActivity.kt
└── webApp/
    ├── build.gradle.kts                      # Build Web
    └── src/webMain/
        └── kotlin/.../main.kt
```

## Base de Datos (SQLDelight)

### Tabla UsuarioEntity
| Columna | Tipo | Descripción |
|---|---|---|
| id | TEXT | Identificador único |
| nombre | TEXT | Nombre del usuario |
| correo | TEXT | Correo electrónico |
| universidad | TEXT | Universidad |
| programa | TEXT | Programa académico |

### Tabla AsistenciaEntity
| Columna | Tipo | Descripción |
|---|---|---|
| id | TEXT | Identificador único |
| fecha | TEXT | Fecha de la clase |
| materia | TEXT | Nombre de la materia |
| estado | TEXT | Presente/Ausente/Justificado |

### Tabla PagoEntity
| Columna | Tipo | Descripción |
|---|---|---|
| id | TEXT | Identificador único |
| concepto | TEXT | Concepto del pago |
| valor | REAL | Valor del pago |
| fecha | TEXT | Fecha del pago |
| estado | TEXT | Pagado/Pendiente |

### Tabla NewsEntity
| Columna | Tipo | Descripción |
|---|---|---|
| id | TEXT | Identificador único |
| title | TEXT | Título de la noticia |
| description | TEXT | Descripción |
| image | TEXT | URL de la imagen |
| url | TEXT | URL del artículo |
| publishedAt | TEXT | Fecha de publicación |
| category | TEXT | Categoría (educación, tecnología, ciencia, telecomunicaciones) |
| timestamp | INTEGER | Marca de tiempo para caché |

## Dependencias

### Producción
- `kotlinx-serialization-json` - Serialización JSON
- `ktor-client-core`, `ktor-client-content-negotiation`, `ktor-serialization-kotlinx-json`, `ktor-client-logging` - Cliente HTTP
- `ktor-client-okhttp` - Engine HTTP para Android
- `ktor-client-js` - Engine HTTP para Web
- `sqldelight-runtime`, `sqldelight-coroutines` - Persistencia SQLite
- `sqldelight-android-driver` - Driver SQLDelight Android
- `koin-core`, `koin-compose-multiplatform` - Inyección de dependencias
- `lifecycle-viewmodel-compose`, `lifecycle-runtime-compose` - ViewModel Compose
- `kotlinx-coroutines-core` - Corrutinas
- `navigation-compose` - Navegación

## Instrucciones de Compilación

### Android
```bash
./gradlew :androidApp:assembleDebug
```

### Web (WASM)
```bash
./gradlew :webApp:wasmJsBrowserDistribution
```

## Capturas Esperadas

### Android
- SplashScreen → LoginScreen → DashboardScreen
- Dashboard con tarjetas de estadísticas y gráficos Canvas
- NoticiasScreen con 4 pestañas (Educación, Tecnología, Ciencia, Telecomunicaciones)
- Indicador de conectividad 🟢/🔴 en Dashboard

### Web
- Misma funcionalidad que Android en navegador
- Noticias offline con datos mock (sin API key)
- Persistencia en memoria (InMemory) para Wasm

---

**Proyecto Universitario - Programación Móvil Multiplataforma**
