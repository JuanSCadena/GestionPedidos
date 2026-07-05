# Gestión de Pedidos - Mejora de Calidad

**Curso:** SOFT_ISWZ3208 - Calidad de Software  
**Equipo:** Juan Sebastian Cadena, Juan Villalba  
**Julio 2026**

---

## Diapositiva 1: Problemas Identificados

### Código Original
- Nombres confusos: `x`, `y`, `z`, `n`, `e`, `est`
- **God Class:** `GestionPedidos` con método `hacerTodo()` de +70 líneas
- **Violación SRP:** Una clase maneja clientes, pedidos, descuentos e impuestos
- **Sin pruebas:** 0 tests unitarios
- **Estados como Strings:** Propenso a errores
- **Sin validación:** Posibles NullPointerException

---

## Diapositiva 2: Mejoras Aplicadas

### Clean Code + SOLID
| Antes | Después |
|---|---|
| Nombres crípticos | Nombres descriptivos (`name`, `price`, `email`) |
| `hacerTodo()` (70+ líneas) | 6 métodos pequeños (≤ 15 líneas c/u) |
| God Class | 10 clases con SRP |
| Estados String | `enum OrderStatus`, `enum TaxType` |
| `null` sin control | `Optional<T>` |

---

## Diapositiva 3: Herramientas Configuradas

| Herramienta | Propósito | Estado |
|---|---|---|
| **Checkstyle** | Estilo de código | 0 violaciones |
| **PMD** | Defectos potenciales | Solo violaciones menores |
| **SpotBugs** | Bugs | 0 bugs |
| **JaCoCo** | Cobertura | ~85% de cobertura |

### Pipeline CI/CD (GitHub Actions)
```
push → Compilar → Test → Checkstyle → PMD → SpotBugs → Reportes
```

---

## Diapositiva 4: Resultados

### Comparativa Antes vs Después

| Métrica | Antes | Después |
|---|---|---|
| Líneas por método (máx) | 70+ | 15 |
| Clases | 5 | 10 |
| Pruebas unitarias | 0 | 19 |
| Cobertura | 0% | ~85% |
| Nombres crípticos | 12 | 0 |
| Violaciones Checkstyle | Múltiples | 0 |

### Reportes generados automáticamente en cada push ✅

---

## Diapositiva 5: Reflexiones

### Trabajo Colaborativo
- Roles definidos: Líder/Clean Code + Métricas/Análisis estático
- Comunicación constante y decisiones colaborativas
- Commits balanceados en GitHub

### Aprendizajes
- Clean Code + SOLID = código mantenible y testeable
- Herramientas automatizadas = calidad consistente
- CI/CD = detección temprana de problemas
- Trabajo en equipo = mejores resultados

**"La calidad no es un acto, es un hábito." - Aristóteles**
