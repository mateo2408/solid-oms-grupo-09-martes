# Guía de compilación, ejecución, pruebas y gestión de cambios

**Calidad de Software — Semana 11 | Order Management System**

## 1. Requisitos y preparación

- JDK 8 o superior (incluye `java` y `javac`).
- Git instalado.
- Cuenta de GitHub y acceso al repositorio del equipo.
- Editor de código o IDE de tu elección (opcional).

No se requiere Maven, Gradle, JUnit ni dependencias externas.

Abre una terminal en la raíz del proyecto (la carpeta descomprimida o clonada), donde se encuentran `src`, `test` y `README.md`. Los comandos siguientes funcionan en CMD, PowerShell, Bash y terminales habituales de macOS y Linux.

Verifica el ambiente:

```sh
java -version
javac -version
git --version
```

Si `javac` no está disponible, comprueba que tienes un JDK instalado y configurado en PATH.

## 2. Compilación y ejecución de los tres sistemas

Cada carpeta contiene un sistema independiente y su propio punto de entrada; compílalos en directorios de salida separados:

```sh
mkdir -p out/birds out/work out/OMS
```

### Sistema de aves

```sh
javac -d out/birds -sourcepath src src/birds/BirdSystemMain.java
java -cp out/birds birds.BirdSystemMain
```

### Sistema de trabajo

```sh
javac -d out/work -sourcepath src src/work/WorkSystemMain.java
java -cp out/work work.WorkSystemMain
```

### OMS y demás ejemplos

```sh
javac -d out/OMS -sourcepath src src/OMS/Main.java
java -cp out/OMS OMS.Main
```

Los puntos de entrada usan los paquetes `birds`, `work` y `OMS`; `-sourcepath src` permite resolver los fuentes de cada paquete.

La aplicación principal conserva los ejemplos de notificación y procesa tres pedidos:

```text
Processing order: Order #12345
Sending email: Order processed: Order #12345
Processing order: Order #67890
Sending SMS: Order processed: Order #67890
InVOICEA01 | total cents=9500 | collected cents=9500
EMAIL: Order confirmed: A01
InVOICEA02 | total cents=18000 | collected cents=0
EMAIL: Order confirmed: A02
InVOICEA03 | total cents=8000 | collected cents=8000
EMAIL: Order confirmed: A03
```

| Pedido | Cliente | Valor original | Descuento | Total | Cobrado inmediatamente |
|---|---|---:|---:|---:|---:|
| A01 | Regular | $100 | 5 % | $95 | $95 |
| A02 | Premium | $200 | 10 % | $180 | $0 |
| A03 | VIP | $100 | 20 % | $80 | $80 |

Los importes se manejan en centavos enteros para evitar los problemas de representación binaria de `double`. El pedido A02 utiliza pago diferido: su total es $180, pero no se cobra inmediatamente.

## 4. Compilación y ejecución de pruebas de regresión

Compila las pruebas del sistema de pedidos contra sus fuentes y clases:

```sh
javac -cp out/OMS -d out/OMS -sourcepath src test/OMS/OrderManagementTest.java
```

Ejecuta las pruebas:

```sh
java -cp out/OMS OMS.OrderManagementTest
```

La clase `OrderManagementTest` utiliza Java puro. Cada comprobación exitosa imprime `PASS`; una comprobación fallida lanza `AssertionError` y detiene la ejecución. No requiere JUnit ni activar `-ea`.

Para verificar las políticas de descuento REGULAR, PREMIUM, OTHER y VIP (10000 centavos -> 8000 centavos para VIP), compila y ejecuta la comprobación adicional:

```sh
javac -cp out/OMS -d out/OMS -sourcepath src test/OMS/DiscountPolicyTest.java
java -cp out/OMS OMS.DiscountPolicyTest
```

Para comprobar el contrato de pagos inmediato y diferido, incluyendo el procesamiento, almacenamiento, factura y notificación de ambos pedidos:

```sh
javac -cp out/OMS -d out/OMS -sourcepath src test/OMS/PaymentContractTest.java
java -cp out/OMS OMS.PaymentContractTest
```

Para comprobar descuentos, pagos y notificaciones por correo de REGULAR, PREMIUM diferido y VIP, incluyendo sus facturas:

```sh
javac -cp out/OMS -d out/OMS -sourcepath src test/OMS/OrderNotificationTest.java
java -cp out/OMS OMS.OrderNotificationTest
```

Para comprobar la sustitución entre los repositorios en memoria y ordenado, incluyendo el resultado null para pedidos inexistentes:

```sh
javac -cp out/OMS -d out/OMS -sourcepath src test/OMS/OrderRepositoryTest.java
java -cp out/OMS OMS.OrderRepositoryTest
```

| Prueba | Comportamiento esperado |
|---|---|
| Regular discount | Total de 9500 centavos |
| Premium discount | Total de 18000 centavos |
| No discount | Total sin descuento de 10000 centavos |
| Immediate payment | Cobro de 9500 centavos |
| Deferred payment | Cobro inmediato de 0 centavos |
| Stored regular order | Pedido regular recuperable |
| Stored deferred order | Pedido diferido recuperable |
| Unknown order | Resultado nulo para un pedido inexistente |

Al finalizar correctamente, aparece:

```text
Passed: 8
```

También se imprimen las facturas y notificaciones correspondientes a los pedidos de prueba.

**Importante:** las pruebas de regresión verifican el comportamiento funcional cubierto por las comprobaciones, no certifican el cumplimiento de SOLID. La calidad del diseño se evalúa mediante revisión del código y justificación técnica.

## 5. Configuración inicial de Git y GitHub

Realiza esta configuración una sola vez, cuando el docente haya conformado los equipos y antes de comenzar SRP. El código original debe estar sin refactorizaciones y las ocho pruebas iniciales deben ser exitosas. Cada equipo utilizará un único repositorio durante las tres sesiones.

### 5.1. Inicializar el repositorio local (un integrante por equipo)

Desde la raíz del proyecto, ejecuta `git status`. Si Git indica que no existe un repositorio, inicialízalo:

```sh
git init
git branch -M main
```

Si ya existe un repositorio, verifica con `git rev-parse --show-toplevel` que su raíz corresponde al proyecto. No reinicialices un repositorio del equipo ni trabajes dentro de otro repositorio por accidente.

Configura tu identidad únicamente para este repositorio:

```sh
git config --local user.name "Nombre del estudiante"
git config --local user.email "correo-del-estudiante"
git config user.name
git config user.email
```

Reemplaza los valores con tus datos. Usa un correo asociado a GitHub o el correo privado que proporciona GitHub.

### 5.2. Registrar la línea base original

El archivo `.gitignore` incluido excluye `out/`, `*.class`, `.idea/` y `.vscode/`. No es necesario crearlo nuevamente.

Si el repositorio es nuevo y el proyecto está sin modificaciones, registra el código original:

```sh
git status
git add .
git diff --staged
git status
git commit -m "chore: register original OMS project"
git log --oneline
```

Comprueba que el historial contiene el primer commit y que no se incluyen archivos compilados ni credenciales. Si ya existe el commit original del equipo, no lo repitas.

Opcionalmente, identifica la línea base con una etiqueta:

```sh
git tag v1.0-base
```

Si ya modificaste el código sin registrar la línea base, conserva tu trabajo en otra carpeta, descomprime una copia limpia del ZIP original y registra primero esa versión. Después copia tus cambios, verifica las pruebas y crea el commit de refactorización.

### 5.3. Crear y conectar el repositorio remoto

Un integrante crea un repositorio privado en https://github.com/new, por ejemplo `solid-oms-grupo-01`. Créalo vacío, sin README, licencia ni `.gitignore` adicionales.

Desde la raíz del repositorio local, sustituye la URL de ejemplo por la real:

```sh
git remote add origin https://github.com/USUARIO/solid-oms-grupo-01.git
git remote -v
git push -u origin main
```

Si `origin` ya existe, verifica que corresponde al repositorio correcto antes de continuar; no lo agregues nuevamente. Si creaste la etiqueta inicial, publícala también:

```sh
git push origin v1.0-base
```

Autentícate mediante el mecanismo disponible (gestor de credenciales, token de acceso personal para HTTPS o SSH con la URL correspondiente). No incluyas tokens en archivos, comandos guardados ni en el repositorio.

Verifica en GitHub que el código original y el commit inicial estén disponibles.

### 5.4. Incorporar a los integrantes del equipo

El propietario invita a los demás integrantes y al docente al repositorio. Una vez aceptada la invitación, cada integrante clona el repositorio desde su directorio de trabajo:

```sh
git clone https://github.com/USUARIO/solid-oms-grupo-01.git
cd solid-oms-grupo-01
git config --local user.name "Nombre del estudiante"
git config --local user.email "correo-del-estudiante"
```

Los integrantes que clonan el repositorio no deben ejecutar `git init` ni crear otro repositorio independiente.

### 5.5. Verificar antes de comenzar SRP

```sh
git status
git log --oneline
git remote -v
```

Comprueba que el repositorio corresponde al equipo, que existe el commit original y que no hay cambios pendientes. Cada integrante debe utilizar su propia identidad Git.

## 6. Flujo de trabajo durante las refactorizaciones

Para mantener el foco en SOLID, trabajaremos de manera coordinada y secuencial sobre `main`. No es necesario crear ramas adicionales. Evita modificar simultáneamente los mismos archivos sin coordinación.

### 6.1. Actualizar el repositorio antes de trabajar

```sh
git status
git pull --ff-only origin main
```

Ejecuta el segundo comando únicamente si no tienes cambios locales pendientes y estás en `main`. Si hay divergencias o cambios pendientes, coordina con el equipo antes de continuar.

### 6.2. Analizar, refactorizar y verificar

1. Ejecuta la aplicación y las pruebas antes de modificar el código.
2. Identifica el problema de diseño y propone una solución.
3. Implementa la refactorización correspondiente al principio revisado.
4. Elimina los archivos compilados antiguos antes de recompilar. Puedes borrar únicamente la carpeta `out` desde el explorador y volver a crearla con `mkdir out`.
5. Repite los comandos de compilación y ejecución de las secciones 2 a 4.
6. Conserva las ocho comprobaciones originales. Si cambian las interfaces públicas, adapta la preparación o invocación de las pruebas sin eliminar ni debilitar sus comprobaciones.
7. Comprueba también los escenarios adicionales de cada principio, como el descuento VIP o la sustitución del repositorio. Las ocho pruebas iniciales no cubren funcionalidades nuevas. Conserva las comprobaciones adicionales como pruebas o escenarios ejecutables y documenta aquí cómo reproducirlos.
8. Registra el problema, la solución y el beneficio en `README.md`. Actualiza esta guía si cambian los comandos de ejecución.

### 6.3. Registrar y publicar los cambios

Revisa el estado y las diferencias antes de registrar los cambios:

```sh
git status
git diff
```

Por ejemplo, después de separar la facturación en la aplicación guiada del recurso SRP:

```sh
git add src/OMS/InvoiceGenerator.java src/OMS/OrderService.java README.md
git diff --staged
git commit -m "refactor: extract invoice generation"
git push origin main
git log --oneline
```

En las siguientes actividades, ajusta los archivos y el mensaje del commit a los cambios realmente realizados. Incluye las pruebas y esta guía cuando se hayan modificado. Verifica en GitHub que el commit esté publicado.

Ejemplos de mensajes para continuar:

```text
refactor: complete SRP
refactor: apply OCP
feat: add VIP discount
refactor: apply LSP
refactor: apply ISP
refactor: apply DIP
```

Si Git rechaza el `push` o informa de divergencias, solicita apoyo al docente. No utilices `git push --force` ni elimines cambios de otros integrantes.

### 6.4. Verificación final

- El proyecto compila y ejecuta correctamente.
- Las ocho pruebas originales son exitosas y se verificaron los escenarios adicionales.
- El README registra las mejoras de los cinco principios SOLID.
- El historial contiene el código original y las refactorizaciones incrementales.
- Los cambios finales están publicados y el docente tiene acceso al repositorio.

No se necesitan capturas de pantalla como evidencia de ejecución. La carpeta `out` permanece excluida del control de versiones. No vuelvas a ejecutar `git init` para cada principio SOLID.
