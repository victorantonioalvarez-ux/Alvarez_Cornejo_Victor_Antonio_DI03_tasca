Markdown

# Reloj Digital (Java Swing)

Componente visual `RelojDigital` desarrollado en Java Swing que implementa el patrón de diseño JavaBeans, permitiendo mostrar la hora en tiempo real y gestionar eventos de alarma personalizados.

## Estructura del proyecto

El paquete `reloj` contiene las siguientes clases:

* **`RelojDigital.java`**: Componente principal que extiende de `JLabel` e implementa `Serializable`. Se encarga de actualizar la hora cada segundo mediante un `java.util.Timer`, alternar entre formato de 12 y 24 horas, y verificar si debe dispararse la alarma.
* **`AlarmaEvent.java`**: Clase que hereda de `EventObject` y encapsula la información de la alarma cuando esta se activa (hora, minuto y mensaje personalizado).
* **`AlarmaListener.java`**: Interfaz que extiende de `EventListener` y define el método `alarmaActivada(AlarmaEvent evt)` para escuchar los disparos de la alarma.
* **`PruebaReloj.java` / `PruebaReloj.form`**: Ventana de ejemplo (`JFrame`) diseñada en NetBeans que integra el componente `RelojDigital`, permitiendo cambiar el formato horario, programar una alarma y cancelarla.

## Características principales

* **Formatos horarios**: Soporta visualización en formato 24 horas (`HH:mm:ss`) y 12 horas (`hh:mm:ss a`).
* **Gestión de alarmas**: Permite configurar hora (0-23), minutos (0-59), estado (activa/inactiva) y mensaje de aviso (por defecto `"RING RING"`).
* **Arquitectura orientada a eventos**: Notifica a todos los listeners suscritos exactamente una vez durante el minuto en que coincide la hora programada.

## Ejemplo de uso

```java
// Instanciar el componente
RelojDigital reloj = new RelojDigital();

// Configurar formato 24 horas
reloj.setFormato24(true);

// Registrar un listener para capturar el evento de alarma
reloj.addAlarmaListener(evt -> {
    System.out.println("Alarma a las " + evt.getHora() + ":" + evt.getMinuto() + " - " + evt.getMensaje());
});

// Programar y activar la alarma
reloj.setHoraAlarma(8);
reloj.setMinutoAlarma(30);
reloj.setMensajeAlarma("Hora de despertar");
reloj.setAlarmaActiva(true);
