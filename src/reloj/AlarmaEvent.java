/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reloj;

import java.util.EventObject;

/**
 *
 * @author v
 */
public class AlarmaEvent extends EventObject{
    
    private final int hora;
    private final int minuto;
    private final String mensaje;

    public AlarmaEvent(int hora, int minuto, String mensaje, Object source) {
        super(source);
        this.hora = hora;
        this.minuto = minuto;
        this.mensaje = mensaje;
    }

    public int getHora() {
        return hora;
    }

    public int getMinuto() {
        return minuto;
    }

    public String getMensaje() {
        return mensaje;
    }
    
}
