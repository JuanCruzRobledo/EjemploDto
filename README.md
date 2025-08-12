# Proyecto: Ejemplo de DTO Clásico y DTO con `record` en Java

## 📌 Descripción

Este proyecto es un ejemplo práctico en **Java puro** que muestra cómo usar **DTOs** (Data Transfer Objects) para transferir datos entre capas de una aplicación, manteniendo el desacoplamiento y controlando qué información se expone.

Se presentan dos implementaciones de DTO:

- **DTO clásico**: Clase con constructores, getters y setters.
- **DTO con `record`** (Java 14+): Implementación moderna y concisa, inmutable por defecto.

El proyecto también incluye una **Entidad** (`Persona`) con más atributos que los que expone el DTO, para ilustrar cómo proteger datos internos y mostrar solo la información necesaria.

---

## 📂 Estructura del Proyecto

```
tu_proyecto/
│
├── src/
│   ├── Main.java               # Punto de entrada, interacción con el usuario
│   ├── Controlador.java        # Capa intermedia entre Main y Servicio
│   ├── Servicio.java           # Contiene la "base de datos" simulada
│   ├── Persona.java            # Entidad con todos los atributos
│   ├── PersonaDto.java         # DTO clásico (nombre y domicilio)
│   ├── PersonaRecordDto.java   # DTO con record (nombre y domicilio)
│   └── DomicilioDto.java       # DTO para la dirección
```

---

## Diagrama de clases

![Diagrama de Clases](Diagrama-Clases.png)

---

## 🔄 Flujo del Programa

1. **Main**
    - Pide al usuario el nombre de la persona a buscar mediante `Scanner`.
    - Envía el nombre al **Controlador**.

2. **Controlador**
    - Recibe el nombre y consulta al **Servicio**.
    - Convierte la **Entidad** `Persona` en un **DTO** (solo nombre y domicilio).

3. **Servicio**
    - Contiene una lista simulada de personas (entidad `Persona`).
    - Devuelve la entidad correspondiente si coincide el nombre.

4. **DTO**
    - Transfiere solo la información necesaria de la entidad a la capa que la solicita.

---

## 🎯 Objetivo

- Mostrar cómo un **DTO** actúa como intermediario entre capas para evitar exponer datos sensibles.
- Comparar la implementación de un **DTO clásico** frente a un **DTO con `record`**.
- Ilustrar cómo mantener bajo el acoplamiento y mejorar la mantenibilidad del código.

---

## ▶️ Ejecución

1. Asegúrate de tener **Java 14 o superior** (para usar `record`).
2. Compila los archivos desde la carpeta `src/`:

   ```bash
   javac Main.java Controlador.java Servicio.java Persona.java PersonaDto.java PersonaRecordDto.java DomicilioDto.java
   ```

3. Ejecuta el programa:

   ```bash
   java Main
   ```

4. Ingresa un nombre que exista en la lista para ver la información.

---

## 📖 Ejemplo de Uso

```
------------------------------------
        Buscador de Personas        
------------------------------------
Ingrese el nombre de la persona a buscar: Juan

--- ¡Persona encontrada! ---
Nombre: Juan
Vive en: Calle B 456
```

---

## 💡 Notas

- **Entidad `Persona`**: Contiene atributos extra como `apellido`, `edad` y `email` que no se exponen en el DTO.
- **DTO clásico**: Más código repetitivo (constructores, getters y setters).
- **DTO con `record`**: Código más conciso e inmutable por defecto.
- Este proyecto es solo un ejemplo y no utiliza frameworks ni mapeo ORM.
