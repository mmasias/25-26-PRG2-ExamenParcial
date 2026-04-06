# 🎉 Sistema de Organización de Fiesta Privada

Autor: Izan Herranz

## 1. Visión general del proyecto

Este proyecto representa un pequeño sistema de gestión de eventos orientado a una fiesta privada. El programa permite dar de alta invitados, enviar invitaciones, confirmar o rechazar asistencia en función del aforo disponible y controlar también los elementos del menú contratados para el evento.

Además, el sistema incluye una simulación completa desde la clase principal para comprobar que la lógica implementada funciona correctamente en un caso realista.

---

## 2. Objetivo del desarrollo

La finalidad principal del ejercicio es aplicar programación orientada a objetos mediante varias clases que colaboran entre sí, cada una con una responsabilidad concreta.

El sistema debe ser capaz de:

- almacenar la información general de una fiesta,
- registrar invitados sin repetirlos,
- controlar el límite de asistentes confirmados,
- gestionar productos del menú,
- calcular automáticamente el coste total contratado,
- y mostrar por consola el resultado final del proceso.

---

## 3. Organización de clases

| Clase | Función dentro del sistema | Idea principal |
|------|-----------------------------|----------------|
| `Fiesta` | Coordina el evento completo | Centraliza invitados, menú y control de aforo |
| `Invitado` | Representa a cada persona invitada | Guarda nombre, teléfono y estado de asistencia |
| `ItemMenu` | Modela cada elemento del menú | Calcula su coste según unidades y precio |
| `Main` | Ejecuta la simulación | Crea objetos y prueba el comportamiento del sistema |

---

## 4. Diseño del sistema

### Clase `Fiesta`
Es la clase principal del programa. Contiene la información básica del evento: nombre, fecha, lugar y aforo. Además, mantiene dos listas internas:

- una lista de invitados,
- y una lista de elementos del menú.

Desde esta clase se realizan las operaciones más importantes del sistema:

- agregar invitados,
- enviar invitaciones,
- confirmar asistencia,
- rechazar asistencia,
- añadir productos al menú,
- contar asistentes confirmados,
- calcular el coste total del menú.

También incorpora un método privado de apoyo para localizar invitados a través de su teléfono, evitando así búsquedas repetidas y manteniendo encapsulada la lógica interna.

### Clase `Invitado`
Esta clase representa a cada persona invitada al evento. Cada invitado dispone de:

- nombre,
- teléfono,
- estado de asistencia.

El estado se controla internamente mediante tres posibilidades:

- `PENDIENTE`
- `CONFIRMADO`
- `RECHAZADO`

La clase ofrece métodos para cambiar ese estado y también para consultar en qué situación se encuentra cada invitado.

### Clase `ItemMenu`
Cada objeto de esta clase representa un producto o servicio del menú del evento. Guarda:

- tipo,
- nombre,
- número de unidades,
- precio unitario.

Su función más importante es calcular el coste total de ese elemento, multiplicando unidades por precio unitario.

### Clase `Main`
La clase principal construye un caso de prueba completo. No contiene la lógica del negocio, sino que se encarga de usar las demás clases para demostrar que el sistema funciona correctamente.

---

## 5. Control de aforo

Uno de los aspectos más importantes del programa es el control del aforo. Esta responsabilidad recae en la clase `Fiesta`, ya que es la única que conoce cuántos invitados hay confirmados y cuál es la capacidad máxima permitida.

Cuando se intenta confirmar la asistencia de una persona:

1. se busca al invitado mediante su teléfono,
2. se comprueba si ya estaba confirmado,
3. se calcula cuántas personas hay confirmadas en ese momento,
4. y solo se autoriza la confirmación si todavía quedan plazas.

Si el aforo ya está completo, el sistema cambia automáticamente el estado del invitado a rechazado.

De esta manera, el programa evita superar la capacidad fijada para el evento.

---

## 6. Gestión del menú

La fiesta también dispone de una lista de elementos contratados para el menú. Cada vez que se añade un `ItemMenu`, este queda almacenado en la lista del evento.

Posteriormente, el método `getCostosTotalMenu()` recorre todos los elementos y suma sus costes individuales. Esto permite obtener de forma automática el importe final del menú sin necesidad de cálculos externos.

---

## 7. Caso de prueba implementado

Para verificar el comportamiento del sistema se ha preparado una simulación sencilla pero útil.

### Configuración inicial
Se crea una fiesta con los siguientes datos:

- nombre: `Cumpleaños de Carlos`
- fecha: `15/04/2025`
- lugar: `Salón Principal`
- aforo: `2`

### Invitados creados
Se registran tres invitados:

- María López
- Pedro Sánchez
- Laura García

### Flujo de prueba
El programa realiza las siguientes acciones:

- añade los tres invitados a la fiesta,
- envía las invitaciones,
- confirma la asistencia de María,
- confirma la asistencia de Pedro,
- intenta confirmar también la de Laura.

Como el aforo máximo es de 2 personas, Laura no puede ser aceptada y queda marcada como rechazada.

Después se incorporan tres elementos al menú:

- refrescos,
- pizzas,
- agua mineral.

Finalmente, el programa muestra:

- el estado final de cada invitado,
- el número de confirmados,
- y el coste total del menú.

---

## 8. Resultado esperado por consola

```text
Invitación enviada a María López - Tel: 600123456
Invitación enviada a Pedro Sánchez - Tel: 600789012
Invitación enviada a Laura García - Tel: 600345678

Estado invitados:
María López - Tel: 600123456 - Confirmado
Pedro Sánchez - Tel: 600789012 - Confirmado
Laura García - Tel: 600345678 - Rechazado

Confirmados: 2
Coste total del menú: 174.0€