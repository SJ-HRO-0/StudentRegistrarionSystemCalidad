# Sistema de Registro de Estudiantes

Proyecto base para el trabajo práctico grupal de Calidad de Software.

## Integrantes

- Juan José Aráuz
- Jonathan Miño
- Lenin Cando
- Sebastian Cruz

## Proyecto asignado

Grupo 2: Sistema de Registro de Estudiantes.

El sistema permite registrar y listar estudiantes con su nombre y calificación. El código inicial contiene problemas intencionales de calidad para aplicar refactorización, métricas y análisis automatizado.

## Herramientas configuradas

- Maven
- JUnit 5
- JaCoCo
- Checkstyle
- PMD
- GitHub Actions

## Comandos principales

Ejecutar pruebas y análisis de calidad:

```bash
mvn clean verify
```

Ejecutar solo pruebas:

```bash
mvn test
```

Generar reporte de cobertura JaCoCo:

```bash
mvn test jacoco:report
```

Los reportes quedan en la carpeta `target/`.

## Estado inicial del proyecto

El código se conserva con problemas de calidad predefinidos para que el equipo pueda comparar el antes y el después:

- Nombres poco descriptivos.
- Baja cohesión.
- Uso de listas paralelas.
- Falta de validaciones.
- Lógica de negocio mezclada con salida por consola.
- Cobertura de pruebas insuficiente.
