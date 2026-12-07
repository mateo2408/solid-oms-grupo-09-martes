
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

La verificación funcional de esta tabla corresponde únicamente al sistema OMS. Los sistemas de aves y trabajadores no forman parte de estas pruebas. Los comandos reproducibles están en `GUIA_EJECUCION.md`.

| Comprobación OMS | Resultado |
|------------------|-----------|
| Compilación y ejecución de `OMS.Main` | PASS |
| Ocho comprobaciones de regresión originales (`OrderManagementTest`) | PASS (8/8) |
| Descuentos REGULAR (5 %), PREMIUM (10 %), OTHER (0 %) y VIP (20 %) | PASS |
| Cobro inmediato con tarjeta y pago diferido sin cobro inmediato | PASS |
| Pedido almacenado y consulta por identificador; pedido inexistente | PASS |
| Facturas y confirmaciones por correo para los pedidos procesados | PASS |
| Sustitución de `MemoryOrderRepository` por `SortedOrderRepository` sin cambiar `OrderService` | PASS |

## 5. Conclusión grupal

Como equipo, concluimos que la mejora más significativa fue separar la lógica de negocio de los detalles de políticas, pagos, notificaciones y almacenamiento. Los contratos pequeños y explícitos permiten extender y sustituir esas capacidades sin reescribir la coordinación de pedidos. La ejecución de OMS y las pruebas —incluidos VIP, pago diferido y repositorio alternativo— muestran que es posible mejorar la estructura conservando el comportamiento esperado.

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

### Respuestas

1. Porque coordinaba el procesamiento de pedidos y además generaba facturas y enviaba notificaciones; esos motivos de cambio son independientes.
2. `InvoiceGenerator`, que concentra la generación y el formato de las facturas.
3. No. Una clase puede tener varios métodos y seguir teniendo una sola responsabilidad cohesiva; SRP se refiere a tener un único motivo de cambio, no a limitar el número de métodos.
4. Porque el procesador original seleccionaba el comportamiento con lógica condicional acoplada a los tipos conocidos; añadir otro tipo requería modificar esa lógica estable.
5. El consumidor programa contra un contrato común y cada implementación aporta su comportamiento. Así puede añadirse una nueva modalidad compatible sin cambiar el código que coordina el procesamiento.
6. No. Un `if` o `switch` puede ser apropiado para una decisión local; hay una tensión con OCP cuando para cada nueva variante se debe editar repetidamente la lógica central que debería permanecer estable.
7. Porque `Penguin` heredaba una capacidad de vuelo que no puede cumplir. El subtipo no conserva las expectativas que el consumidor tiene del tipo base.
8. `instanceof` solo desplaza la selección de tipos al consumidor y lo obliga a conocer subtipos; no corrige el contrato de herencia incoherente.
9. Incumple la poscondición del contrato: para una entrada válida, el subtipo devuelve un resultado fuera del rango garantizado.
10. Porque el contrato inicial agrupaba operaciones de correo, SMS y push, aunque algunas implementaciones y consumidores solo podían soportar o necesitaban correo.
11. `WorkManager` depende únicamente de la capacidad `work()` que utiliza, sin acoplarse a operaciones adicionales de `Worker`; cualquier implementación de `Workable` compatible puede sustituirlo.
12. No. La cantidad de métodos por sí sola no determina una violación; la interfaz es adecuada si sus operaciones forman un contrato cohesivo para sus consumidores.
13. No. Aunque el atributo tenga tipo `NotificationService`, crear `EmailService` internamente mantiene el acoplamiento a la implementación concreta y evita sustituirla desde fuera.
14. DIP es el principio de diseño: los componentes de alto nivel y bajo nivel deben depender de abstracciones. La inyección de dependencias es una técnica para proporcionar esas dependencias desde el exterior.
15. Permite inyectar dobles o implementaciones alternativas del contrato, aislar el componente bajo prueba y verificar sus resultados sin depender de un mecanismo concreto de almacenamiento.
