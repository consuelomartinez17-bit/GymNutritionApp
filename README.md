# 🥗 GymNutritionApp

Aplicación de escritorio desarrollada en Java para gestionar información nutricional de usuarios, calcular requerimientos alimenticios y mantener un historial de registros.

## 📋 Descripción

GymNutritionApp permite registrar personas, almacenar sus datos nutricionales y generar recomendaciones mediante una interfaz gráfica amigable desarrollada con Swing.

El proyecto fue desarrollado como parte del proceso de aprendizaje de Programación Orientada a Objetos y desarrollo de aplicaciones Java.

---

## ✨ Funcionalidades

- Registro de usuarios.
- Gestión de información nutricional.
- Cálculo de dietas.
- Historial de registros.
- Exportación de datos a Excel.
- Interfaz gráfica desarrollada con Swing.
- Persistencia de datos mediante archivos.

---

## 🛠️ Tecnologías utilizadas

- Java
- Maven
- Swing
- FlatLaf
- Apache POI (Exportación Excel)

---

## 📂 Estructura del proyecto

```text
src
├── data
│   ├── ExportadorExcel
│   └── GestorArchivo
│
├── logic
│   └── CalculadorDieta
│
├── model
│   ├── Persona
│   ├── Dieta
│   ├── PreferenciasAlimentarias
│   └── RegistroDieta
│
└── ui
    ├── VentanaPrincipal
    ├── VentanaCuestionario
    └── VentanaHistorial
```

## 🚀 Cómo ejecutar

### Requisitos

- Java 25 o superior
- Maven

### Clonar repositorio

```bash
git clone https://github.com/consuelomartinez17-bit/GymNutritionApp.git
```

### Ejecutar

```bash
mvn clean install
mvn exec:java
```

---

## 👩‍💻 Autor

Consuelo Martinez

Proyecto desarrollado con fines académicos y de aprendizaje.

---

## 📚 Aprendizajes obtenidos

Durante el desarrollo de este proyecto se aplicaron conceptos como:

- Programación Orientada a Objetos.
- Encapsulamiento.
- Organización por capas.
- Manejo de archivos.
- Interfaces gráficas con Swing.
- Uso de Maven.
- Control de versiones con Git y GitHub.
