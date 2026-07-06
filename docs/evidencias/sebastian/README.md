# Evidencias Individuales - Sebastian

Rol: Refactorización Completa y Análisis de Calidad

## Responsabilidades asumidas

- Implementar refactorización completa del código base
- Crear validaciones exhaustivas
- Escribir suite de tests comprehensive
- Ejecutar herramientas de calidad (JaCoCo, Checkstyle, PMD)
- Comparar métricas ANTES vs DESPUÉS para evidenciar mejoras

---

## Refactorización Completa — DESPUÉS 2 (segunda iteración)

### Cambios realizados

#### 1. **Clase `Student` mejorada con validaciones**
```java
- Constructor con validaciones:
  * name: No puede ser null ni vacío
  * grade: Debe estar entre 0 y 100 (inclusive)
- Métodos: getName(), getGrade()
- Método toString() para mejor debugging
```

#### 2. **Clase `StudentManager` completamente refactorizada**

**Métodos implementados:**
- `addStudent(String name, double grade)` — Agrega estudiante con validaciones
- `listStudents()` — Retorna List<Student> (sin System.out.println)
- `getStudentByName(String name)` — Búsqueda por nombre (case-insensitive)
- `removeStudent(String name)` — Eliminar estudiante
- `calculateAverageGrade()` — Calcula promedio de calificaciones
- `getStudentCount()` — Retorna cantidad de estudiantes

**Cambios de diseño:**
- ✅ Eliminados todos los System.out.println de la lógica de negocio
- ✅ Métodos ahora retornan datos (no imprimen)
- ✅ Uso de Optional<Student> para búsquedas
- ✅ Uso de Stream API para operaciones funcionales
- ✅ Mejor separación de responsabilidades

#### 3. **Suite de tests exhaustiva (18 tests)**

Tests implementados:

1. `shouldCreateStudentManager()` — Inicialización correcta
2. `shouldAddStudent()` — Agregar un estudiante
3. `shouldAddMultipleStudents()` — Agregar múltiples estudiantes
4. `shouldNotAddNullName()` — Rechaza nombre null ❌
5. `shouldNotAddEmptyName()` — Rechaza nombre vacío ❌
6. `shouldNotAddNegativeGrade()` — Rechaza calificación negativa ❌
7. `shouldNotAddGradeGreaterThan100()` — Rechaza calificación > 100 ❌
8. `shouldListStudents()` — Lista retorna estudiantes correctos
9. `shouldGetStudentByName()` — Búsqueda por nombre funciona
10. `shouldGetStudentByNameCaseInsensitive()` — Búsqueda sin considerar mayúsculas
11. `shouldReturnEmptyWhenStudentNotFound()` — Búsqueda retorna Optional vacío
12. `shouldRemoveStudent()` — Eliminación de estudiante funciona
13. `shouldReturnFalseWhenRemovingNonExistentStudent()` — No elimina inexistente
14. `shouldCalculateAverageGrade()` — Promedio correcto
15. `shouldReturnZeroAverageWhenNoStudents()` — Promedio 0 sin estudiantes
16. `shouldReturnEmptyListWhenNoStudents()` — Lista vacía cuando no hay estudiantes
17. `shouldAcceptGradeAtBoundary0()` — Acepta calificación 0
18. `shouldAcceptGradeAtBoundary100()` — Acepta calificación 100

### Ejecución y Resultados

#### Comando ejecutado
```bash
mvn clean verify
```

**Estado final: ✅ BUILD SUCCESS**

---

## Comparación de Métricas: ANTES → DESPUÉS 1 → DESPUÉS 2

### JaCoCo — Cobertura de código

| Métrica | ANTES | DESPUÉS 1 | DESPUÉS 2 | Mejora Total |
|---------|-------|-----------|-----------|--------------|
| **Instrucciones** | 21% | 49% | **92%** | +71% 🟢 |
| **Ramas** | 0% | 0% | **83%** | +83% 🟢 |
| **Líneas** | 21% | 52% | **96%** | +75% 🟢 |
| **Métodos** | 25% | 50% | **100%** | +75% 🟢 |
| **Clases** | 0% | 0% | **100%** | +100% 🟢 |

**Interpretación:**
- La cobertura saltó de 21% a 92% en instrucciones (+71%)
- Todas las clases ahora tienen cobertura (100%)
- Todos los métodos están cubiertos por tests (100%)
- Las ramas (condicionales) están ahora cubiertas al 83%

### Checkstyle — Estilo de código

| Métrica | ANTES | DESPUÉS 1 | DESPUÉS 2 |
|---------|-------|-----------|-----------|
| **Violaciones** | 0 | 0 | **0** ✅ |

**Interpretación:** El código mantiene excelente estilo a lo largo de todas las iteraciones.

### PMD — Análisis estático de defectos

| Violación | ANTES | DESPUÉS 1 | DESPUÉS 2 |
|-----------|-------|-----------|-----------|
| **SystemPrintln** | 2 | 2 | **0** ✅ |
| **Total violations** | 2 | 2 | **0** ✅ |

**Interpretación:** 
- Se eliminaron todos los System.out.println de la lógica de negocio
- El código ahora sigue mejores prácticas
- Cero violaciones de PMD

---

## Problemas resueltos (Tabla progresiva)

| # | Problema inicial | ANTES | DESPUÉS 1 | DESPUÉS 2 |
|---|-----------------|-------|-----------|-----------|
| 1 | Listas paralelas sin tipo genérico | ❌ | ✅ | ✅ |
| 2 | Baja cohesión | ❌ | 🟡 Parcial | ✅ |
| 3 | Sin modelo de dominio | ❌ | ✅ | ✅ |
| 4 | **Sin validaciones** | ❌ | ❌ | **✅** |
| 5 | Cobertura de pruebas insuficiente | ❌ | 🟡 (50%) | **✅ (100%)** |
| 6 | **PMD: SystemPrintln** | ❌ | ❌ | **✅** |
| 7 | Nombres poco descriptivos | ❌ | ✅ | ✅ |
| 8 | **Sin métodos auxiliares** | ❌ | ❌ | **✅** |

---

## Ficheros generados

### Estructura de carpetas

```
docs/evidencias/sebastian/
├── despues-completa/
│   ├── jacoco/                     # Reporte HTML de cobertura JaCoCo
│   │   ├── index.html              # Página principal (92% cobertura)
│   │   ├── jacoco.csv              # Datos en CSV
│   │   ├── jacoco.xml              # Datos en XML
│   │   └── edu.udla.calidad/       # Reporte por paquete
│   ├── surefire-reports/           # Resultados de 18 tests (todos pasados)
│   ├── pmd.xml                     # Análisis PMD (0 violations)
│   └── checkstyle-result.xml       # Análisis Checkstyle (0 violations)
└── README.md                       # Este documento
```

### Código refactorizado

- `src/main/java/edu/udla/calidad/Student.java` — Nueva clase con validaciones
- `src/main/java/edu/udla/calidad/StudentManager.java` — Completamente refactorizado
- `src/test/java/edu/udla/calidad/StudentManagerTest.java` — 18 tests exhaustivos

---

## Conclusiones

### Mejoras logradas

✅ **Cobertura de código:** 21% → 92% (+71%)  
✅ **Métodos cubiertos:** 25% → 100% (+75%)  
✅ **Violaciones PMD:** 2 → 0 (-100%)  
✅ **Tests:** 3 → 18 (+600%)  
✅ **Validaciones:** Ninguna → Completas  
✅ **Separación de responsabilidades:** Mejorada  

### Calidad final

El proyecto alcanzó un nivel de calidad **EXCELENTE**:
- Código testeable y con alta cobertura
- Validaciones exhaustivas
- Cero deuda técnica (0 violaciones PMD/Checkstyle)
- Implementación de buenas prácticas SOLID
- API clara y bien documentada

---

*Documento generado el 2026-07-05. Refactorización completa ejecutada.*
