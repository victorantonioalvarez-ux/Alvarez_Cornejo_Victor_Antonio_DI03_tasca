/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reloj;

import java.util.EventListener;

/**
 *
 * @author v
 */
public interface AlarmListener extends EventListener {
    void alarmaActivada(AlarmaEvent evt);
}
