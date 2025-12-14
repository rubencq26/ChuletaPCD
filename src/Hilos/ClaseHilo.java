/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Hilos;

import java.util.concurrent.Semaphore;

/**
 *
 * @author rubco
 */
public class ClaseHilo extends Thread{
    
    private Semaphore sem;
    
    public ClaseHilo(Semaphore sem){
        this.sem = sem;
    }

    @Override
    public void run() {
        try {
            sem.acquire(); // El hilo resta uno al contador del semaforo, si se queda en 0 se detiene
            sem.release(); // El hilo suma uno al contador o si hay hilos detenidos despierta al primero que fue detenido
        } catch (InterruptedException ex) {
            System.getLogger(ClaseHilo.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
    }
    
    
    
}
