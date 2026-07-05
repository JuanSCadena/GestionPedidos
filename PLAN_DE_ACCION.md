# Plan de Acción - Gestión de Pedidos

**Curso:** SOFT_ISWZ3208 - Calidad de Software
**Fecha:** Julio 2026
**Equipo:** 2 integrantes

---

## 1. Roles y Responsabilidades

| Integrante | Rol Principal | Rol Secundario | Responsabilidades |
|---|---|---|---|
| **Juan Sebastian Cadena** | Líder del equipo | Responsable de revisión manual (Clean Code) | Coordinar el trabajo, supervisar integración, aplicar principios Clean Code y SOLID en la refactorización |
| **Juan Villalba** | Responsable de análisis de métricas | Responsable de análisis estático | Definir e interpretar métricas, configurar SonarQube/Checkstyle/PMD/SpotBugs, generar reportes |

### Justificación de Roles
- **Juan Sebastian Cadena** asume el liderazgo y la revisión manual porque tiene experiencia en diseño de software y buenas prácticas de codificación.
- **Juan Villalba** se encarga del análisis estático y métricas debido a su conocimiento en herramientas de calidad automatizadas.

---

## 2. Problemas de Calidad Identificados

### 2.1 Código Inicial (Versión Original)

El proyecto base contiene los siguientes problemas predefinidos:

| # | Problema | Archivo | Descripción |
|---|---|---|---|
| 1 | **Nombres confusos** | `Producto.java` | Variables `x`, `y`, `z` en lugar de `id`, `name`, `price` |
| 2 | **Nombres confusos** | `Cliente.java` | Variables `n`, `e`, `t` en lugar de `name`, `email`, `phone` |
| 3 | **Nombres confusos** | `Pedido.java` | Variables `c`, `p`, `est`, `t` en lugar de nombres descriptivos |
| 4 | **Método largo / God Class** | `GestionPedidos.java` | Método `hacerTodo()` con ~70 líneas que mezcla creación, descuentos, cambios de estado y reportes |
| 5 | **Baja cohesión** | `GestionPedidos.java` | Una sola clase maneja clientes, pedidos, descuentos, impuestos y validaciones |
| 6 | **Violación SRP** | `GestionPedidos.java` | No separa responsabilidades de servicio, repositorio, y lógica de negocio |
| 7 | **Cobertura insuficiente** | Sin tests | No existe ninguna prueba unitaria |
| 8 | **Código duplicado** | `GestionPedidos.java` | Lógica de creación de pedidos repetida |
| 9 | **Sin enumeraciones** | `GestionPedidos.java` | Estados representados como Strings (`"PENDIENTE"`, `"ENVIADO"`) |
| 10 | **Falta de validación** | `GestionPedidos.java` | No hay manejo de errores ni Optional |

### 2.2 Evidencia de Problemas

```java
// Ejemplo 1: Nombres confusos en Producto (original)
public class Producto {
    private int x;        // ¿qué es x?
    private String y;     // ¿qué es y?
    private double z;     // ¿qué es z?
}

// Ejemplo 2: Método God Class en GestionPedidos
public void hacerTodo() {
    // 70+ líneas mezclando creación de productos,
    // cálculo de descuentos, cambios de estado,
    // impresión de reportes, etc.
}
```

---

## 3. Estrategias Propuestas

### 3.1 Técnicas de Calidad a Implementar

| Técnica | Principio | Cómo se aplica |
|---|---|---|
| **Clean Code** | Nombres significativos | Renombrar variables/métodos con nombres autodescriptivos |
| **Clean Code** | Métodos pequeños | Dividir `hacerTodo()` en métodos de ≤ 30 líneas |
| **SOLID - SRP** | Single Responsibility | Separar en: `OrderService`, `CustomerService`, `TaxCalculator`, `OrderRepository`, `CustomerRepository` |
| **SOLID - OCP** | Open/Closed | Usar `enum OrderStatus` y `enum TaxType` para extensiones futuras |
| **Clean Code** | Manejo de errores | Usar `Optional` para evitar nulls y validar datos |
| **Clean Code** | Pruebas | Agregar tests unitarios con JUnit 5 |

### 3.2 Métricas Propuestas

| Métrica | Herramienta | Valor Esperado |
|---|---|---|
| Cobertura de línea | JaCoCo | ≥ 80% |
| Violaciones de estilo | Checkstyle | 0 violaciones críticas |
| Defectos de código | PMD | 0 errores de alta prioridad |
| Bugs potenciales | SpotBugs | 0 bugs reportados |
| Longitud de métodos | Checkstyle | ≤ 30 líneas |
| Número de parámetros | Checkstyle | ≤ 5 por método |

### 3.3 Plugins a Utilizar

| Plugin | Versión | Función |
|---|---|---|
| `maven-checkstyle-plugin` | 3.4.0 | Verificar estilo de código |
| `jacoco-maven-plugin` | 0.8.12 | Medir cobertura de pruebas |
| `maven-pmd-plugin` | 3.22.0 | Detectar defectos potenciales |
| `spotbugs-maven-plugin` | 4.8.6.2 | Encontrar bugs mediante análisis estático |

---

## 4. Plan de Implementación

| Fase | Actividad | Responsable | Tiempo |
|---|---|---|---|
| 1 | Análisis del código base y documentación de problemas | Ambos | 1h |
| 2 | Refactorización de modelos (nombres, tipos, SRP) | Juan Sebastian Cadena | 30min |
| 3 | Refactorización de servicios (Clean Code + SOLID) | Juan Sebastian Cadena | 1h |
| 4 | Creación de repositorios (separación de datos) | Juan Sebastian Cadena | 30min |
| 5 | Configuración de Checkstyle, PMD, SpotBugs | Juan Villalba | 30min |
| 6 | Configuración de JaCoCo y cobertura | Juan Villalba | 30min |
| 7 | Escritura de pruebas unitarias | Ambos | 1h |
| 8 | Configuración de GitHub Actions CI/CD | Juan Villalba | 30min |
| 9 | Generación de reportes y verificación | Ambos | 30min |
| 10 | Documentación final | Ambos | 1h |

---

## 5. Herramientas y Configuración

### 5.1 Checkstyle (config/checkstyle.xml)
Reglas configuradas: nombres de variables, longitud de métodos (≤ 30), número de parámetros (≤ 5), indentación, imports, llaves, etc.

### 5.2 PMD (config/pmd-rules.xml)
Reglas: best practices, code style, design, error prone, performance, security.

### 5.3 SpotBugs (config/spotbugs-exclude.xml)
Filtros de exclusión para código legacy.

### 5.4 GitHub Actions (.github/workflows/ci.yml)
Pipeline que ejecuta en cada push a `main`:
1. Compilación con Maven
2. Pruebas con JaCoCo (cobertura)
3. Checkstyle
4. PMD
5. SpotBugs
6. Subida de reportes como artefactos

---

## 6. Cronograma

| Día | Actividad |
|---|---|
| 29 Jun | Análisis inicial y plan de acción |
| 30 Jun | Refactorización del código |
| 1 Jul | Configuración de herramientas |
| 2 Jul | Pruebas y verificación |
| 3 Jul | Documentación |
| 4 Jul | Presentación |
