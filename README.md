
# Order Management System – Aplicación de SOLID

## 1. Información del equipo

- Grupo: 9
- Integrantes:
  - Martin Burga
  - Mateo Cisneros
  - Sergio Masin

## 2. Objetivo

Mejorar el diseño del proyecto Order Management System mediante
la aplicación de los cinco principios SOLID, conservando su
comportamiento funcional.

## 3. Aplicación de los principios SOLID

| Principio | Violación identificada | Solución implementada | Beneficio obtenido |
|-----------|------------------------|-----------------------|--------------------|
| SRP       | OrderService coordinaba pedidos y también generaba facturas y componía/enviaba notificaciones, responsabilidades con razones de cambio distintas.|La generación de facturas se trasladó a InvoiceGenerator y la composición/envío de notificaciones a OrderNotificationService; OrderService conserva la coordinación del procesamiento.|El formato de factura y los mensajes o canales de notificación pueden cambiar sin modificar OrderService ni afectar el flujo de pedidos.|
| OCP       | DiscountCalculator seleccionaba el porcentaje con condicionales por tipo de cliente, por lo que añadir una categoría exigía modificar la lógica estable.|Se definió DiscountPolicy y se separaron las políticas REGULAR, PREMIUM y OTHER; DiscountCalculator recibe políticas configurables. VIP se añadió registrando VipDiscountPolicy, sin modificar el algoritmo de cálculo.|Se pueden añadir políticas sin editar el cálculo ni alterar el comportamiento existente; los cuatro porcentajes se verifican con test/DiscountPolicyTest.java.|
| LSP       |                        |                       |                    |
| ISP       |                        |                       |                    |
| DIP       |                        |                       |                    |

## 4. Verificación funcional

| Comprobación | Resultado (PASS / FAIL) |
|--------------|-------------------------|
| Compilación y ejecución | |
| Ocho pruebas de regresión originales | |
| Descuento VIP del 20 % | |
| Pago inmediato y diferido | |
| Generación de facturas y notificaciones | |
| Funcionamiento con un repositorio alternativo | |

## 5. Conclusión grupal

Explica brevemente cuál fue la mejora de diseño más significativa
del proyecto y por qué.

Máximo 100 palabras.

## 6. Instrucciones de ejecución

Consultar el archivo GUIA_EJECUCION.md.

Si la refactorización requiere cambios en los comandos de
compilación o ejecución, actualizar dicho archivo.

## 7. Preguntas
1. ¿Por qué OrderService incumplía SRP, aunque funcionaba correctamente?
2. ¿Qué clase debería modificarse ahora para cambiar el formato de una factura?
3. ¿Una clase con varios métodos necesariamente incumple SRP? Justifica tu respuesta.
4. ¿Por qué el procesador original dificulta la extensión?
5. ¿Cómo ayuda el polimorfismo a incorporar nuevos métodos? 
6. ¿Todo if o switch implica una violación de OCP? Justifica.
7. Por qué Penguin incumple LSP aunque Java permita la herencia?
8. ¿Por qué instanceof no corrige el problema de diseño del ejemplo?
9. Si una operación garantiza devolver un valor no negativo y un subtipo devuelve un valor negativo para una entrada válida, ¿qué parte del contrato incumple?
