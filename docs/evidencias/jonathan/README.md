# Evidencias individuales - Jonathan Miño

Rol: Métricas y análisis de calidad.

## Responsabilidades asumidas

- Ejecutar herramientas de calidad (JaCoCo, Checkstyle, PMD) sobre el código original.
- Documentar el estado **ANTES** de cualquier refactorización.
- Comparar métricas **ANTES vs DESPUÉS** para evidenciar mejoras.
- Interpretar los resultados y explicar qué mejoró y por qué.

## Estado actual del proyecto (ANTES de refactorización)

### Herramientas ejecutadas

Se ejecutó `mvn clean verify` sobre el código original (Commit inicial del repositorio). Las herramientas configuradas son:

| Herramienta   | Versión   | Propósito                          |
|---------------|-----------|------------------------------------|
| JUnit 5       | 5.10.3    | Testing                            |
| JaCoCo        | 0.8.12    | Cobertura de código                |
| Checkstyle    | 9.3       | Estilo de código                   |
| PMD           | 7.3.0     | Análisis estático / detección de defectos |

### Resultados obtenidos

#### JaCoCo — Cobertura de código

| Métrica       | Missed | Covered | Total | Cobertura |
|---------------|--------|---------|-------|-----------|
| Instrucciones | 49     | 13      | 62    | **21%**   |
| Ramas         | 2      | 0       | 2     | **0%**    |
| Líneas        | 11     | 3       | 14    | **21%**   |
| Métodos       | 3      | 1       | 4     | **25%**   |
| Clases        | 1      | 0       | 1     | **0%**    |

#### Checkstyle — Estilo de código

**0 violaciones.** El código cumple con las reglas de estilo configuradas (AvoidStarImport, UnusedImports, NeedBraces, OneStatementPerLine, naming conventions, max 120 caracteres por línea).

#### PMD — Defectos detectados

**2 violaciones** encontradas:

| #  | Archivo         | Línea | Regla           | Descripción                     |
|----|-----------------|-------|-----------------|---------------------------------|
| 1  | StudentManager  | 13    | SystemPrintln   | Uso de System.out en addStudent |
| 2  | StudentManager  | 18    | SystemPrintln   | Uso de System.out en listStudents |

Además, 1 error de configuración: la regla `LoosePackageCoupling` no tiene paquetes o clases especificados.

### Problemas detectados inicialmente

1. **Listas paralelas sin tipo genérico** — `List students` y `List grades` (raw types).
2. **Baja cohesión** — Una sola clase `StudentManager` maneja almacenamiento, lógica de negocio y salida por consola.
3. **Sin modelo de dominio** — No existe una clase `Student` que encapsule nombre y calificación.
4. **Sin validaciones** — No se valida `null` en nombres ni notas negativas o fuera de rango.
5. **Cobertura de pruebas insuficiente** — Solo 1 test que verifica `assertNotNull`, no prueba `addStudent` ni `listStudents`.
6. **PMD: SystemPrintln** — La lógica de negocio está mezclada con salida por consola.
7. **Nombres poco descriptivos** — Parámetros `s` y `g`, variables sin significado claro.

### Reportes generados

Los reportes completos se encuentran en:

```
docs/evidencias/jonathan/antes/
├── jacoco/                     # Reporte HTML de cobertura JaCoCo
│   ├── index.html              # Página principal del reporte
│   ├── jacoco.csv              # Datos de cobertura en CSV
│   ├── jacoco.xml              # Datos de cobertura en XML
│   └── edu.udla.calidad/       # Reporte por paquete/clase
├── surefire-reports/           # Resultados de pruebas unitarias
├── pmd.xml                     # Reporte de análisis PMD
└── checkstyle-result.xml       # Reporte de análisis Checkstyle
```

### Interpretación inicial

El proyecto base presenta **problemas intencionales de calidad** que sirven como línea base para medir mejoras:

- La **cobertura del 21%** es muy baja; solo 1 de 4 métodos está parcialmente cubierto.
- Las **2 violaciones de PMD** indican malas prácticas (System.out en lógica de negocio).
- La **estructura del código** tiene baja cohesión y nulo encapsulamiento.

En las siguientes fases se aplicarán refactorizaciones para mejorar estas métricas y se documentará la comparación.

---

## Refactorización Parcial — DESPUÉS (primera iteración)

### Cambios realizados

1. **Creación de clase `Student`** — Nuevo modelo de dominio con `name` y `grade`.
2. **Reemplazo de listas paralelas** — `List students` + `List grades` → `List<Student>`.
3. **Parámetros con nombre descriptivo** — `s` → `name`, `g` → `grade`.
4. **Nuevo método `getStudentCount()`** — Para exponer el tamaño de la lista.
5. **Tests adicionales** — Se agregaron 2 tests: `shouldAddStudent` y `shouldAddMultipleStudents`.

**Lo que se dejó intencionalmente sin hacer** (para una segunda iteración):
- Validaciones (null, notas negativas).
- Eliminación de `System.out.println`.
- Tests para `listStudents`.
- Métodos adicionales (buscar, eliminar, promedio).

### Resultados — Comparación ANTES vs DESPUÉS

#### JaCoCo — Cobertura de código

| Métrica       | ANTES    | DESPUÉS  | Mejora        |
|---------------|----------|----------|---------------|
| Instrucciones | **21%**  | **49%**  | +28% 🟢       |
| Ramas         | **0%**   | **0%**   | Sin cambio    |
| Líneas        | **21%**  | **52%**  | +31% 🟢       |
| Métodos       | **25%**  | **50%**  | +25% 🟢       |
| Clases        | **0%**   | **0%**   | Sin cambio    |

#### Checkstyle

| ANTES | DESPUÉS | Cambio |
|-------|---------|--------|
| 0 violaciones | 0 violaciones | Sin cambio ✅ |

#### PMD

| ANTES | DESPUÉS | Cambio |
|-------|---------|--------|
| 2 SystemPrintln | 2 SystemPrintln | Sin cambio (aún presente System.out) ❌ |

### Interpretación de la mejora

- **La cobertura subió de 21% a 49%** porque se agregaron tests que ejercitan `addStudent` y `getStudentCount`, y se creó la clase `Student` que también es cubierta parcialmente.
- **PMD se mantiene igual** porque deliberadamente no se eliminaron los `System.out.println` — esto se hará en la siguiente iteración.
- **Checkstyle sin cambios** porque el código original ya cumplía las reglas de estilo y los nuevos archivos también las respetan.
- Las **ramas siguen en 0%** porque no hay condicionales (`if/else`) en el código; esto mejorará cuando se agreguen validaciones.

### Problemas resueltos vs pendientes

| # | Problema inicial | Estado |
|---|-----------------|--------|
| 1 | Listas paralelas sin tipo genérico | ✅ Resuelto (`List<Student>`) |
| 2 | Baja cohesión | 🟡 Parcial (Student separado, pero StudentManager sigue mezclado) |
| 3 | Sin modelo de dominio | ✅ Resuelto (clase `Student` creada) |
| 4 | Sin validaciones | ❌ Pendiente |
| 5 | Cobertura de pruebas insuficiente | 🟡 Mejorada (3 tests, 50% métodos) |
| 6 | PMD: SystemPrintln | ❌ Pendiente |
| 7 | Nombres poco descriptivos | ✅ Resuelto (`name`, `grade`, `Student`) |

### Reportes generados

```
docs/evidencias/jonathan/despues-parcial/
├── jacoco/
├── surefire-reports/
├── pmd.xml
└── checkstyle-result.xml
```

---

## Refactorización Completa — DESPUÉS (final - Sebastian Cruz)

### Cambios realizados por el compañero

1. **Clase `Student` con validaciones** — `name` no null/empty, `grade` entre 0-100.
2. **Eliminación parcial de `System.out.println`** — solo queda 1 en `main`.
3. **Métodos adicionales**:
   - `getStudentByName(String name)` — búsqueda case-insensitive.
   - `removeStudent(String name)` — eliminar por nombre.
   - `calculateAverageGrade()` — promedio de calificaciones.
   - `listStudents()` retorna `List<Student>` en vez de imprimir.
4. **18 tests exhaustivos** cubriendo todos los casos (válidos, inválidos, bordes).

### Resultados — Comparativa final: ANTES → Parcial → Completo

#### JaCoCo — Cobertura de código

| Métrica       | ANTES    | Parcial  | Completo | Mejora total |
|---------------|----------|----------|----------|--------------|
| Instrucciones | **21%**  | **49%**  | **75%**  | +54% 🟢      |
| Ramas         | **0%**   | **0%**   | **70%**  | +70% 🟢      |
| Líneas        | **21%**  | **52%**  | **74%**  | +53% 🟢      |
| Métodos       | **25%**  | **50%**  | **86%**  | +61% 🟢      |

#### Checkstyle

| ANTES | Parcial | Completo | Cambio |
|-------|---------|----------|--------|
| 0 violaciones | 0 violaciones | 0 violaciones | Sin cambio ✅ |

#### PMD

| ANTES | Parcial | Completo | Cambio |
|-------|---------|----------|--------|
| 2 SystemPrintln | 2 SystemPrintln | **1 SystemPrintln** | Reducción de 2 a 1 🟢 |

### Problemas resueltos — Estado final

| # | Problema inicial | Estado final |
|---|-----------------|--------------|
| 1 | Listas paralelas sin tipo genérico | ✅ Resuelto |
| 2 | Baja cohesión | ✅ Resuelto (StudentManager + Student separados) |
| 3 | Sin modelo de dominio | ✅ Resuelto (clase `Student` con validaciones) |
| 4 | Sin validaciones | ✅ Resuelto (name no null/empty, grade 0-100) |
| 5 | Cobertura de pruebas insuficiente | ✅ Resuelto (18 tests, 86% métodos) |
| 6 | PMD: SystemPrintln | 🟡 Casi resuelto (solo 1 en `main`) |
| 7 | Nombres poco descriptivos | ✅ Resuelto |

### Interpretación final

- La **cobertura subió de 21% a 75%** gracias a los 18 tests que cubren casos válidos, inválidos y bordes.
- Las **ramas pasaron de 0% a 70%** porque las validaciones agregaron condicionales (`if/else`) que ahora están probados.
- **PMD se redujo de 2 a 1** porque Sebastian eliminó los `System.out.println` de `addStudent` y `listStudents`, dejando solo el del `main`.
- **Checkstyle se mantiene en 0** porque el código siempre respetó las reglas de estilo.

### Reportes generados

```
docs/evidencias/jonathan/despues-completo/
├── jacoco/
├── surefire-reports/
├── pmd.xml
└── checkstyle-result.xml
```

---

*Documento generado el 2026-07-05. Actualizado con la comparativa final ANTES → Parcial → Completo.*
