## Clase Gimnasio

Es la clase principal del sistema y la encargada de gestionar toda la lógica del gimnasio. Se encarga de almacenar los socios, las actividades y las reservas utilizando arrays, controlando en todo momento el número de elementos mediante contadores.

Permite añadir nuevas actividades e inscribir socios. También gestiona las reservas, comprobando que el socio exista, esté activo y que la actividad tenga plazas disponibles antes de realizar la reserva.

Además, permite cancelar reservas y consultar la ocupación de una actividad en una fecha concreta. Incluye métodos internos para buscar socios y actividades dentro del sistema.

## Clase Socio

Representa a una persona inscrita en el gimnasio. Cada socio tiene un DNI, un nombre y un estado que indica si está activo o no.

Permite consultar sus datos y verificar si puede realizar reservas. Es una clase sencilla que encapsula la información básica de los usuarios del sistema.

## Clase Actividad

Representa una actividad ofrecida por el gimnasio, como puede ser una clase dirigida. Cada actividad tiene un nombre, un monitor, un horario y un aforo máximo.

Permite consultar esta información y es utilizada para gestionar las reservas, especialmente para controlar el número máximo de participantes permitidos.

## Clase Reserva

Representa la inscripción de un socio en una actividad en una fecha concreta. Relaciona un socio con una actividad y guarda la fecha en la que se realiza la reserva.

Permite acceder a los datos del socio, la actividad y la fecha. Es clave para gestionar la ocupación de las actividades y controlar las plazas disponibles.