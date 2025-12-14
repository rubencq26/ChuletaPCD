/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Hilos;

import java.util.concurrent.Callable;

/**
 *
 * @author rubco
 */
public class ClaseCallable implements Callable<Integer>{

    @Override
    public Integer call() throws Exception {
        System.out.println("Igual que el runnable pero se le pone call y devuelve un valor");
        return 7;
    }
    
    
}
