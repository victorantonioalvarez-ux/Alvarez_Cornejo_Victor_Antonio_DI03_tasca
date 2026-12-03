package reloj;

import java.awt.Color;
import java.awt.Font;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimerTask;
import javax.swing.JLabel;
import java.util.Timer;
import javax.swing.BorderFactory;
import javax.swing.SwingUtilities;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author v
 */
public class RelojDigital extends JLabel implements Serializable {

    private boolean formato24;

    private SimpleDateFormat sdf24h = new SimpleDateFormat("HH:mm:ss");
    private SimpleDateFormat sdf12h = new SimpleDateFormat("hh:mm:ss a");

    private boolean alarmaActiva = false;
    private int horaAlarma = 0;
    private int minutoAlarma = 0;
    private String mensajeAlarma = "RING RING";

    private boolean alarmaDisparada = false;

    public RelojDigital() {
        
        setOpaque(true);
        setBackground(Color.BLACK);
        setForeground(Color.WHITE);
        setFont(new Font("Monospaced", Font.BOLD, 26));
        setHorizontalAlignment(CENTER);
        setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));
        
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                SwingUtilities.invokeLater(() -> {
                    Date horaActual = new Date();
                    if (formato24) {
                        setText(sdf24h.format(horaActual));
                    } else {
                        setText(sdf12h.format(horaActual));
                    }
                    comprobarAlarma(horaActual);
                });
            }
        }, 0, 1000);

    }

    public boolean isFormato24() {
        return formato24;
    }

    public void setFormato24(boolean formato24) {
        this.formato24 = formato24;
    }

    public void setHoraAlarma(int horaAlarma) {
        if (horaAlarma < 0 || horaAlarma > 23) {
            throw new IllegalArgumentException("La hora debe estar entre 0 y 23");
        }
        this.horaAlarma = horaAlarma;
        this.alarmaDisparada = false;
    }

    public void setMinutoAlarma(int minutoAlarma) {
        if (minutoAlarma < 0 || minutoAlarma > 59) {
            throw new IllegalArgumentException("La hora debe estar entre 0 y 59");
        }
        this.minutoAlarma = minutoAlarma;
        this.alarmaDisparada = false;
    }

    public void setAlarmaActiva(boolean alarmaActiva) {
        this.alarmaActiva = alarmaActiva;
        this.alarmaDisparada = false;
    }

    public boolean isAlarmaActiva() {
        return alarmaActiva;
    }

    public int getHoraAlarma() {
        return horaAlarma;
    }

    public int getMinutoAlarma() {
        return minutoAlarma;
    }

    public String getMensajeAlarma() {
        return mensajeAlarma;
    }

    public void setMensajeAlarma(String mensajeAlarma) {
        this.mensajeAlarma = mensajeAlarma;
    }

    public void addAlarmaListener(AlarmaListener l) {
        listenerList.add(AlarmaListener.class, l);
    }

    public void removeAlarmaListener(AlarmaListener l) {
        listenerList.remove(AlarmaListener.class, l);
    }

    protected void fireAlarmaActivada() {
        AlarmaEvent evt = new AlarmaEvent(horaAlarma, minutoAlarma, mensajeAlarma, this);
        Object[] listeners = listenerList.getListenerList();
        for (int i = listeners.length - 2; i >= 0; i -= 2) {
            if (listeners[i] == AlarmaListener.class) {
                ((AlarmaListener) listeners[i + 1]).alarmaActivada(evt);
            }
        }
    }

    private void comprobarAlarma(Date horaActual) {
        Calendar c = Calendar.getInstance();
        c.setTime(horaActual);
        boolean coincide = alarmaActiva
                && c.get(Calendar.HOUR_OF_DAY) == horaAlarma
                && c.get(Calendar.MINUTE) == minutoAlarma;
        if (coincide) {
            if (!alarmaDisparada) {
                alarmaDisparada = true;
                fireAlarmaActivada();
            }
        } else {
            alarmaDisparada = false;
        }
    }
}
