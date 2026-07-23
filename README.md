# ⚽ Sistema de Gestión de Alojamientos - FIFA World Cup 2026 🏆

¡Bienvenido/a al repositorio del proyecto integrador para la materia **Programación Básica I** (Universidad Nacional de La Matanza)!

Este sistema desarrollado en **Java** permite administrar, monitorear y consultar la capacidad ocupacional y disponibilidad de los complejos hotelero-deportivos asignados a las delegaciones nacionales durante la Copa Mundial de Fútbol 2026.

---

## 📌 Características Principales

* 🏨 **Registro de Complejos:** Alta de complejos de hospedaje asociados a una selección nacional con capacidad regulada de habitaciones.
* 👤 **Acreditación de Integrantes:** Registro de miembros de la delegación (jugadores, cuerpo técnico, equipo médico, dirigentes) mediante credenciales únicas.
* 📊 **Cálculo de Ocupación:** Análisis dinámico del porcentaje de saturación e indicadores de disponibilidad en tiempo real.
* 🔍 **Búsqueda y Filtros:** Algoritmos de búsqueda lineal secuencial para consultar hoteles por nombre de selección asignada.
* 📈 **Análisis Estadístico:** Identificación del complejo con mayor nivel de saturación.
* 🔄 **Ordenamiento:** Ordenamiento descendente de complejos según su capacidad máxima utilizando el algoritmo de la burbuja (*Bubble Sort*).

---

## 🛠️ Tecnologías y Herramientas

* **Lenguaje:** Java 8+
* **Paradigma:** Programación Orientada a Objetos (POO)
* **IDE Recomendado:** Eclipse IDE / IntelliJ IDEA
* **Interfaz:** Consola interactiva estilizada con secuencias de escape ANSI para colores y emojis Unicode.

---

## ⚙️ Configuración del Entorno de Desarrollo (Eclipse)

Para visualizar correctamente la interfaz estilizada en la consola al ejecutar la aplicación en Eclipse, aplica la siguiente configuración:

### 1. Codificación de Archivos (Soporte UTF-8)
1. Ve a **Window -> Preferences**.
2. Busca **Workspace** en el menú lateral.
3. En **Text file encoding**, selecciona la opción **Other** y elige **UTF-8**.
4. Haz clic en **Apply and Close**.

### 2. Visualización de Colores ANSI en Consola
1. Ve a **Help -> Eclipse Marketplace...**
2. En la barra de búsqueda escribe **ANSI** e instala **ANSI Escape in Console**.
3. Acepta los términos y reinicia el IDE.

---

## 💻 Estructura del Código

```text
ar.edu.unlam.pb1/
 ├── dominio/
 │    ├── ComplejoHospedaje.java
 │    ├── GestionAlojamientosMundial.java
 │    ├── MiembroDelegacion.java
 │    └── enums/
 │         └── RolDelegacion.java
 └── interfaz/
      ├── InterfazAlojamientoDelegacion.java
      ├── enums/
      │    └── MenuPrincipal.java
      └── formato/
           └── FormatoColorEmojis.java