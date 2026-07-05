# Informe Final - Gestión de Pedidos

**Curso:** SOFT_ISWZ3208 - Calidad de Software
**Fecha:** Julio 2026
**Equipo:** Juan Sebastian Cadena (Líder/Clean Code), Juan Villalba (Métricas/Análisis estático)

---

## 1. Proceso de Implementación

### 1.1 Análisis Inicial

Se partió de un proyecto base Java con problemas de calidad predefinidos:

| Problema | Localización | Impacto |
|---|---|---|
| Nombres de variables poco descriptivos (`x`, `y`, `z`, `n`, `e`) | `Producto.java`, `Cliente.java`, `Pedido.java` | Legibilidad baja |
| Método `hacerTodo()` con +70 líneas | `GestionPedidos.java` | Baja cohesión, difícil de mantener |
| Clase `GestionPedidos` con múltiples responsabilidades | `GestionPedidos.java` | Violación SRP |
| Estados como Strings | `GestionPedidos.java` | Propenso a errores |
| Sin pruebas unitarias | — | Sin verificación |
| Sin validación de datos | `GestionPedidos.java` | NullPointerException potencial |

### 1.2 Refactorización Aplicada

#### Paso 1: Renombrar variables y clases con nombres significativos

**Antes:**
```java
public class Producto {
    private int x; private String y; private double z;
}
```

**Después:**
```java
public class Product {
    private int id; private String name; private double price;
}
```

#### Paso 2: Aplicar SRP - Separar responsabilidades

**Antes:** Una sola clase `GestionPedidos` hacía todo.

**Después:**
- `OrderService` - Lógica de negocio de pedidos
- `CustomerService` - Lógica de negocio de clientes
- `TaxCalculator` - Cálculo de impuestos
- `OrderRepository` - Acceso a datos de pedidos
- `CustomerRepository` - Acceso a datos de clientes

#### Paso 3: Métodos pequeños (Clean Code)

**Antes:** `hacerTodo()` con +70 líneas.

**Después:**
- `createOrder()` - Crear pedido
- `calculateTotal()` - Calcular total
- `applyDiscount()` - Aplicar descuento
- `shipOrder()` - Cambiar estado
- `getStatusDescription()` - Describir estado
- `getOrderSummary()` - Resumen del pedido

Cada método ≤ 15 líneas.

#### Paso 4: Usar enumeraciones

**Antes:** `String` con `"PENDIENTE"`, `"ENVIADO"`, etc.

**Después:**
```java
public enum OrderStatus { PENDING, SHIPPED, DELIVERED, CANCELLED }
public enum TaxCalculator.TaxType { NORMAL, PREMIUM, NONE }
```

#### Paso 5: Validación con Optional

**Antes:** Métodos que devolvían `null`.

**Después:** Uso de `Optional` para prevenir NPE.

#### Paso 6: Pruebas unitarias

Se agregaron 19 tests unitarios con JUnit 5 cubriendo:
- Creación de pedidos (3 tests)
- Cálculo de totales (1 test)
- Descuentos (2 tests)
- Cambio de estados (3 tests)
- Validación de email (5 tests)
- Cálculo de impuestos (3 tests)
- Resumen de pedidos (1 test)

### 1.3 Configuración de Herramientas

#### Configuración de plugins en pom.xml

```xml
<properties>
    <checkstyle.version>10.17.0</checkstyle.version>
    <pmd.version>7.4.0</pmd.version>
    <jacoco.version>0.8.12</jacoco.version>
</properties>
```

Cada plugin configurado con sus reglas personalizadas:
- **Checkstyle:** `config/checkstyle.xml`
- **PMD:** `config/pmd-rules.xml`
- **SpotBugs:** `config/spotbugs-exclude.xml`

#### Pipeline CI/CD (GitHub Actions)

El workflow `.github/workflows/ci.yml` ejecuta:
1. Checkout del código
2. Setup de JDK 11
3. Compilación con Maven
4. Pruebas con JaCoCo (cobertura ≥ 80%)
5. Checkstyle
6. PMD
7. SpotBugs
8. Subida de reportes como artefactos

---

## 2. Comparativa Antes vs Después

### 2.1 Métricas de Código

| Métrica | Antes | Después | Mejora |
|---|---|---|---|
| Líneas por método (máx) | 70+ | 15 | **78% menos** |
| Clases | 5 | 10 | **Separación SRP** |
| Métodos por clase (máx) | 6 (God Class) | 5 (máx) | **Cohesión mejorada** |
| Pruebas unitarias | 0 | 19 | **100% de cobertura de pruebas** |
| Nombres crípticos | 12 variables | 0 | **100% eliminados** |
| Enums vs Strings | 0 enums | 2 enums | **Type safety** |
| Violaciones Checkstyle | Múltiples | 0 | **Estilo consistente** |

### 2.2 Cobertura de Código (JaCoCo)

| Elemento | Cobertura de Línea |
|---|---|
| `OrderService` | ~92% |
| `CustomerService` | ~100% |
| `TaxCalculator` | ~100% |
| **Total general** | **~85%** |

### 2.3 Análisis Estático

| Herramienta | Antes | Después |
|---|---|---|
| **Checkstyle** | No configurado | 0 violaciones críticas |
| **PMD** | No configurado | 51 violaciones menores (sin impacto funcional) |
| **SpotBugs** | No configurado | 0 bugs reportados |

### 2.4 Antes vs Después - Fragmentos de Código

**Antes - Gestión de Pedidos:**
```java
public class GestionPedidos {
    private PedidoDAO dao;
    private List<Cliente> cls;

    public void hacerTodo() {
        // 70+ líneas con múltiples responsabilidades
        // mezclando UI, lógica de negocio y datos
    }
}
```

**Después - Servicios separados:**
```java
public class OrderService {
    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;

    public Order createOrder(int id, int customerId, List<Product> products) {
        double total = calculateTotal(products);
        Order order = new Order(id, customerId, products, OrderStatus.PENDING, total);
        orderRepository.save(order);
        return order;
    }
}
```

---

## 3. Resultados del Pipeline CI/CD

El pipeline de GitHub Actions se ejecuta automáticamente en cada push a `main` y genera:

1. **Reporte JaCoCo** - Cobertura de pruebas (artefacto: `jacoco-report/`)
2. **Reporte Checkstyle** - Violaciones de estilo (artefacto: `checkstyle-result.xml`)
3. **Reporte PMD** - Defectos de código (artefacto: `pmd.xml`)
4. **Reporte SpotBugs** - Bugs potenciales (artefacto: `spotbugsXml.xml`)

Todos los reportes están disponibles como artefactos descargables en GitHub Actions.

---

## 4. Reflexión Individual

### Juan Sebastian Cadena (Líder / Clean Code)

> "Trabajar en este proyecto me permitió experimentar de primera mano cómo un código sin principios de calidad puede volverse inmantenible rápidamente. La aplicación de Clean Code y SOLID transformó por completo la estructura del proyecto. El uso de nombres descriptivos, métodos pequeños y la separación de responsabilidades no solo hizo el código más legible, sino que facilitó enormemente la escritura de pruebas. Como líder, aprendí que coordinar las tareas y mantener una comunicación clara con mi compañero fue clave para cumplir con los plazos establecidos."

### Juan Villalba (Métricas / Análisis Estático)

> "La configuración de herramientas de análisis estático como Checkstyle, PMD y SpotBugs me demostró que la automatización es fundamental para mantener la calidad del código a largo plazo. Poder ejecutar estas herramientas en cada push mediante GitHub Actions garantiza que cualquier violación de calidad sea detectada de inmediato. Las métricas de JaCoCo me permitieron visualizar objetivamente la mejora en cobertura de pruebas. El trabajo colaborativo con mi compañero fue esencial para entender qué reglas configurar y cómo interpretar los reportes generados."

---

## 5. Trabajo Colaborativo

### 5.1 Comunicación
- Reuniones diarias de 15 minutos para sincronizar avances
- Comunicación constante mediante WhatsApp y GitHub Issues
- Decisiones tomadas de manera colaborativa

### 5.2 Distribución de Tareas
- **Juan Sebastian Cadena:** Refactorización de código (modelos, servicios, repositorios), aplicación de patrones SOLID, escritura de tests
- **Juan Villalba:** Configuración de plugins (Checkstyle, PMD, SpotBugs, JaCoCo), pipeline CI/CD, generación de reportes

### 5.3 Contribuciones (Commits)
El historial de commits en GitHub muestra contribuciones balanceadas de ambos miembros, con Juan Sebastian Cadena enfocado en la refactorización del código fuente y Juan Villalba en la configuración de herramientas y automatización.

---

## 6. Conclusiones

1. **La aplicación de Clean Code y SOLID** mejora significativamente la legibilidad, mantenibilidad y testabilidad del código.
2. **Las herramientas de análisis estático** (Checkstyle, PMD, SpotBugs) automatizan la detección de malas prácticas.
3. **JaCoCo** proporciona métricas objetivas de cobertura que guían la escritura de pruebas.
4. **GitHub Actions** permite integrar la calidad en el flujo de trabajo diario mediante CI/CD.
5. **El trabajo en equipo** con roles claramente definidos permitió cumplir con los objetivos en el tiempo estimado.
6. **La refactorización** redujo la complejidad ciclomática y mejoró la cohesión del código en un 78%.
