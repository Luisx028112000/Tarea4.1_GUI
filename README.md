# Tarea 4.1 — Interfaz Gráfica con Java Swing

Aplicación de escritorio desarrollada en **Java (Swing)** dentro de **Apache NetBeans** para capturar y mostrar la información básica de un participante de forma ordenada.

---

## Características principales

- Interfaz gráfica (`JFrame`) clara y fácil de usar.
- Campos para **Matrícula**, **Nombre**, **Apellido** y **Cuatrimestre cursado**.
- Validación para asegurar que todos los campos estén completos antes de guardar.
- Separación de la lógica de datos mediante la clase `ProcesarDatos`.

---

## Capturas de pantalla

### Formulario con datos ingresados
![Captura 1](capturas/Screenshot%202026-12-06%20001952.png)

### Resultado al presionar "Presentar"
![Captura 2](capturas/Screenshot%202026-12-08%20154336.png)

---

## Estructura del proyecto

```text
Tarea4.1_GUI/
├── src/
│   └── principal/
│       ├── InterfazParticipante.java
│       ├── InterfazParticipante.form
│       └── ProcesarDatos.java
└── README.md
