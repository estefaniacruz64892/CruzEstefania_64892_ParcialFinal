# Parcial Final — Estructuras de Datos Aplicadas

## Información general

* **Estudiante:** Estefanía Cruz Quiceno
* **Código:** 64892
* **Lenguaje utilizado:** Java
* **Entorno recomendado:** IntelliJ IDEA
* **Versión de Java:** JDK 25.0.2

---

# Descripción general del proyecto

Este proyecto contiene la solución de los ejercicios prácticos del parcial final de Estructuras de Datos Aplicadas.

Cada ejercicio fue desarrollado buscando no solamente que el programa funcione, sino también justificar las estructuras de datos utilizadas, analizar complejidad temporal y espacial, y explicar las decisiones algorítmicas tomadas.

El proyecto incluye:

* Implementaciones en Java.
* Casos de prueba.
* Explicaciones conceptuales.
* Reflexión crítica.
* Evidencias de ejecución.

---

# Estructura del proyecto

```text
ApellidoNombre_Codigo_ParcialFinal/
├── README.md
├── src/
│   ├── ejercicio_1/
│   ├── ejercicio_2/
│   ├── ejercicio_3/
│   └── ejercicio_4/
│   └── ejercicio_5.txt/
│   └── ejercicio_6.txt/
├── evidencias/
│   ├── pruebas.png
│   └── capturas_opcionales/
└── reflexion_final.md
```

---

# Instrucciones de ejecución

## Opción 1 — IntelliJ IDEA

1. Abrir IntelliJ IDEA.
2. Seleccionar:

    * `File`
    * `Open`
3. Abrir la carpeta del proyecto.
4. Esperar a que IntelliJ configure el proyecto.
5. Ejecutar el archivo `.java` correspondiente a cada ejercicio.

Ejemplo:

```text
Ejercicio1.java
Ejercicio2.java
Ejercicio3.java
Ejercicio4.java
```

6. Ver los resultados en consola.

---

## Opción 2 — Consola / Terminal

### Compilar

Ubicarse en la carpeta `src` y ejecutar:

```bash
javac Ejercicio1.java
javac Ejercicio2.java
javac Ejercicio3.java
javac Ejercicio4.java
```

### Ejecutar

```bash
java Ejercicio1
java Ejercicio2
java Ejercicio3
java Ejercicio4
```

---

# Descripción de cada ejercicio

---

## Ejercicio 1 — Auditoría de solicitudes académicas usando listas

### Objetivo

Gestionar solicitudes académicas eliminando duplicados, reorganizando prioridades y eliminando registros cancelados.

### Estructura de datos utilizada

* Lista enlazada simple.
* HashSet auxiliar para detección eficiente de duplicados.

### Decisiones importantes

Se utilizó una lista enlazada porque el problema requiere:

* recorridos secuenciales,
* eliminación de nodos intermedios,
* reorganización conservando orden relativo.

Para evitar complejidad O(n²) en duplicados se utilizó `HashSet`.

---

## Ejercicio 2 — Validador de trazas usando pilas y colas

### Objetivo

Validar secuencias de navegación de estudiantes durante una evaluación virtual.

### Estructuras utilizadas

* Cola (`Queue`)
* Pila (`Stack`)

### Decisiones importantes

La cola representa el orden cronológico de eventos.

La pila representa el contexto activo de navegación.

No se utilizó una solución genérica de paréntesis balanceados porque el problema incluye validación semántica y contexto específico.

---

## Ejercicio 3 — Procesamiento recursivo de estructuras académicas

### Objetivo

Recorrer una estructura jerárquica académica para:

* contar actividades,
* calcular profundidad,
* buscar elementos,
* imprimir jerarquías.

### Estructura utilizada

Árbol general representado mediante nodos con listas de hijos.

### Decisiones importantes

La recursividad fue elegida porque el problema es naturalmente jerárquico.

Cada nodo representa un subproblema que puede resolverse de forma independiente.

---

## Ejercicio 4 — Asignación de salas usando backtracking

### Objetivo

Asignar evaluaciones a salas respetando restricciones de:

* capacidad,
* horario,
* disponibilidad,
* computadores.

### Técnica utilizada

Backtracking.

### Decisiones importantes

No se utilizó algoritmo voraz porque una decisión local puede impedir una solución global válida.

El algoritmo explora combinaciones posibles y retrocede cuando una asignación parcial deja de ser válida.

---

# Complejidad general

| Ejercicio   | Complejidad aproximada      |
| ----------- | --------------------------- |
| Ejercicio 1 | O(n)                        |
| Ejercicio 2 | O(n)                        |
| Ejercicio 3 | O(n)                        |
| Ejercicio 4 | Exponencial en el peor caso |

---

# Casos de prueba incluidos

Cada ejercicio contiene:

* Caso normal.
* Caso límite.
* Caso que evidencia posibles errores conceptuales.

---

# Dificultades encontradas

Las principales dificultades fueron:

* preservar el orden relativo en listas,
* manejar correctamente el contexto activo en pilas,
* controlar el retroceso correcto en backtracking,
* evitar errores de recursividad infinita.

---

# Decisiones algorítmicas importantes

1. Uso de `HashSet` para optimizar duplicados.
2. Separación de prioridades altas sin ordenar.
3. Uso simultáneo de cola y pila para representar navegación.
4. Uso de recursividad para estructuras jerárquicas.
5. Uso de poda en backtracking.

---


# Declaración de uso de herramientas externas

Sí se utilizaron herramientas de apoyo e inteligencia artificial como apoyo conceptual y revisión de ideas y generación de ejercicios de prueba.

Las herramientas fueron utilizadas para:

* comparar enfoques,
* validar complejidad,
* mejorar organización de explicaciones,
* revisión y corrección de estructura del código,
* generar ejercicios de prueba.

Sin embargo:

* las soluciones fueron adaptadas,
* corregidas,
* verificadas manualmente,
* y justificadas según los requisitos del parcial.

Se detectó que algunas soluciones automáticas ignoraban restricciones importantes, especialmente en preservación de orden relativo y manejo correcto del backtracking.

Por esta razón, todas las propuestas fueron revisadas críticamente antes de ser utilizadas.
Declaración de uso de herramientas externas
