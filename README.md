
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
| OCP       | DiscountCalculator seleccionaba el porcentaje con condicionales por tipo de cliente, por lo que añadir una categoría exigía modificar la lógica estable.|Se definió DiscountPolicy y se separaron las políticas REGULAR, PREMIUM y OTHER; DiscountCalculator recibe políticas configurables. VIP se añadió registrando VipDiscountPolicy, sin modificar el algoritmo de cálculo.|Se pueden añadir políticas sin editar el cálculo ni alterar el comportamiento existente; los cuatro porcentajes se verifican con test/OMS/DiscountPolicyTest.java.|
| LSP       | Payment documentaba que toda modalidad cobraba el importe completo, pero DeferredPayment devolvía cero y OrderService necesitaba identificar ese subtipo; el contrato no representaba el comportamiento de negocio.|Se definió un contrato común: pay acepta importes no negativos y devuelve un cobro inmediato entre cero y el importe solicitado. La implementación base valida ese rango; CreditCardPayment cobra el total y DeferredPayment cobra cero. OrderService invoca únicamente el contrato.|Los consumidores pueden procesar ambas modalidades de forma polimórfica y confiar en el rango del cobro, mientras el pago diferido sigue siendo válido sin comprobaciones de tipos concretos.|
| ISP       | NotificationService agrupaba correo, SMS y push, pero EmailNotification y el componente de confirmación solo soportan/usan correo; esto obligaba a declarar capacidades no disponibles y exponía operaciones innecesarias al consumidor.|Se segregó el contrato en EmailNotificationChannel, SmsNotificationChannel y PushNotificationChannel. EmailNotification implementa únicamente el canal de correo y OrderNotificationService depende solo de EmailNotificationChannel.|Los consumidores solo conocen las operaciones que usan y cada canal puede evolucionar o implementarse independientemente, sin métodos que fallen por capacidad no soportada; la confirmación por correo se conserva.|
| DIP       | OrderService dependía directamente de MemoryOrderRepository y lo creaba internamente, acoplando el procesamiento a una sola estrategia de almacenamiento.|Se introdujo el contrato OrderRepository para guardar y consultar pedidos; MemoryOrderRepository y SortedOrderRepository lo implementan. OrderService recibe el repositorio mediante su constructor y Main configura explícitamente el almacenamiento en memoria.|La lógica de pedidos funciona con mecanismos de almacenamiento sustituibles sin cambios; ambas implementaciones conservan la consulta por ID y devuelven null para pedidos inexistentes.|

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

## 7. Organización del código

| Carpeta | Contenido | Punto de entrada |
|---|---|---|
| `src/birds` | Sistema de aves y comportamiento de vuelo | `BirdSystemMain` |
| `src/work` | Sistema de trabajadores, trabajo y alimentación | `WorkSystemMain` |
| `src/OMS` | Aplicación OMS y demás ejemplos | `OMS.Main` |

Cada carpeta tiene su propio punto de entrada. Las clases de inicio tienen nombres distintos para permitir compilar todo el código junto sin conflictos.

## 8. Preguntas
1. ¿Por qué OrderService incumplía SRP, aunque funcionaba correctamente?
2. ¿Qué clase debería modificarse ahora para cambiar el formato de una factura?
3. ¿Una clase con varios métodos necesariamente incumple SRP? Justifica tu respuesta.
4. ¿Por qué el procesador original dificulta la extensión?
5. ¿Cómo ayuda el polimorfismo a incorporar nuevos métodos? 
6. ¿Todo if o switch implica una violación de OCP? Justifica.
7. Por qué Penguin incumple LSP aunque Java permita la herencia?
8. ¿Por qué instanceof no corrige el problema de diseño del ejemplo?
9. Si una operación garantiza devolver un valor no negativo y un subtipo devuelve un valor negativo para una entrada válida, ¿qué parte del contrato incumple?
10. ¿Por qué el código inicial incumple ISP aunque el programa funcione correctamente?
11. Si WorkManager solamente utiliza work(), ¿qué beneficio obtiene al depender de Workable en lugar de Worker?
12. ¿Una interfaz que contiene cinco métodos necesariamente incumple ISP? Justifica tu respuesta.
13. Si OrderProcessor declara un atributo de tipo NotificationService, pero crea internamente una instancia de EmailService, ¿ha eliminado completamente su dependencia concreta? Justifica tu respuesta.
14. ¿Cuál es la diferencia entre el principio DIP y la técnica de inyección de dependencias?
15. ¿Cómo contribuye DIP a facilitar las pruebas unitarias de software?