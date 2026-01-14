# TecmiNuevos - Sistema de Ventas de Vehículos

![TecmiNuevos](https://img.shields.io/badge/TecmiNuevos-Sistema%20de%20Ventas-red)
![Java](https://img.shields.io/badge/Java-11-orange)
![JavaFX](https://img.shields.io/badge/JavaFX-17.0.2-blue)
![Maven](https://img.shields.io/badge/Maven-3.9-green)

Sistema de gestión y ventas de vehículos nuevos y seminuevos desarrollado en Java con JavaFX.

## 🚗 Características

- **Catálogo de Vehículos**: Visualización de vehículos nuevos y seminuevos
- **Gestión de Extras**: Selección de accesorios y extras para vehículos nuevos
- **Carrito de Compras**: Sistema de carrito con cálculo automático de totales e IVA
- **Generación de Tickets**: Creación automática de tickets en PDF
- **Base de Datos SQLite**: Almacenamiento persistente de vehículos y extras
- **Interfaz Moderna**: Diseño limpio con colores corporativos (blanco y rojo Mazda)
- **Carga de Imágenes**: Integración con URLs de imágenes desde Unsplash

## 🛠️ Tecnologías Utilizadas

- **Java 11**: Lenguaje de programación
- **JavaFX 17.0.2**: Framework para la interfaz gráfica
- **Maven 3.9**: Gestión de dependencias y construcción
- **SQLite 3.44.1.0**: Base de datos embebida
- **iText 5.5.13.3**: Generación de documentos PDF

## 📋 Requisitos Previos

- Java JDK 11 o superior
- Apache Maven 3.9 o superior
- Windows PowerShell (para scripts de ejecución)

## 🚀 Instalación

### 1. Clonar o descargar el proyecto

```bash
cd TecmiNuevos
```

### 2. Instalar dependencias

```powershell
.\INSTALAR_DEPENDENCIAS.ps1
```

O manualmente con Maven:

```bash
mvn clean install
```

## ▶️ Ejecución

### Usando el script (recomendado):

```powershell
.\EJECUTAR.ps1
```

### Usando Maven directamente:

```bash
mvn javafx:run
```

## 📁 Estructura del Proyecto

```
TecmiNuevos/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── tecminuevos/
│                   ├── App.java                    # Clase principal
│                   ├── modelo/                     # Modelos de datos
│                   │   ├── Vehiculo.java
│                   │   ├── VehiculoNuevo.java
│                   │   ├── VehiculoSeminuevo.java
│                   │   ├── Extra.java
│                   │   └── Ticket.java
│                   ├── vista/                      # Interfaces gráficas
│                   │   ├── VentanaPrincipal.java
│                   │   └── DialogoExtras.java
│                   ├── controlador/               # Lógica de negocio
│                   │   └── ControladorVentas.java
│                   └── servicios/                 # Servicios
│                       ├── BaseDatos.java
│                       ├── GeneradorPDF.java
│                       └── RepositorioVehiculos.java
├── pom.xml                                        # Configuración Maven
├── EJECUTAR.ps1                                   # Script de ejecución
├── INSTALAR_DEPENDENCIAS.ps1                      # Script de instalación
└── README.md                                      # Este archivo
```

## 🎨 Diseño

La aplicación utiliza un esquema de colores profesional:

- **Color Principal**: Rojo Mazda (#CC0000)
- **Fondo**: Blanco (#FFFFFF)
- **Tarjetas**: Gris Claro (#FAFAFA)
- **Bordes**: Gris (#E0E0E0)
- **Texto**: Gris Oscuro (#333333)

## 📝 Funcionalidades Principales

### Catálogo de Vehículos
- Visualización en tarjetas con imágenes
- Filtros por tipo (Todos, Nuevos, Seminuevos, Sedan, SUV)
- Información detallada de cada vehículo

### Gestión de Extras (Vehículos Nuevos)
- 10 extras disponibles en 4 categorías
- Selección múltiple con precios dinámicos
- Categorías: Confort, Tecnología, Seguridad, Entretenimiento, Estética

### Sistema de Ventas
- Carrito de compras interactivo
- Cálculo automático de IVA (16%)
- Generación de tickets en PDF
- Información del cliente

## 🗄️ Base de Datos

La aplicación utiliza SQLite con las siguientes tablas:

- **vehiculos**: Almacena información de vehículos
- **extras**: Catálogo de extras disponibles
- **vehiculo_extras**: Relación entre vehículos y extras

## 📄 Generación de PDFs

Los tickets se generan automáticamente en formato PDF con:
- Logotipo y branding de TecmiNuevos
- Información del cliente y fecha
- Detalle de vehículos comprados
- Cálculo de subtotal, IVA y total
- Pie de página corporativo

## 👥 Patrones de Diseño

- **Singleton**: Implementado en `BaseDatos`
- **Template Method**: Implementado en `Vehiculo`
- **Factory**: Creación de vehículos nuevos y seminuevos
- **Observer**: En la actualización del carrito de compras

## 🐛 Solución de Problemas

### Error: "No se puede encontrar o cargar la clase principal"
```bash
mvn clean compile
mvn javafx:run
```

### Error: "Maven no está en el PATH"
Asegúrate de tener Maven instalado y agregado a las variables de entorno.

### Las imágenes no cargan
Verifica tu conexión a Internet. Las imágenes se cargan desde Unsplash.

## 📞 Soporte

Para problemas o sugerencias, por favor contacta al equipo de desarrollo.

## 📜 Licencia

Este proyecto es propiedad de TecmiNuevos. Todos los derechos reservados.

---

**TecmiNuevos** - Tu mejor elección en vehículos 🚗
