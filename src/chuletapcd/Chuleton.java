/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chuletapcd;

import Hilos.ClaseCallable;
import Hilos.ClaseHilo;
import Hilos.Remoto;
import IRemota.IRemoto;
import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 *
 * @author rubco
 */
public class Chuleton {

    boolean esperando = true;

    public void generadorDeHilos() throws InterruptedException {

        ArrayList<Thread> hilos = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            ClaseHilo h = new ClaseHilo(new Semaphore(1));
            h.start();
            hilos.add(h);
        }

        for (Thread h : hilos) {
            h.join();
        }

    }

    public synchronized void paraHilo(ClaseHilo hilo) throws InterruptedException {
        while (esperando) {
            hilo.wait();
        }
    }

    public synchronized void despiertaHilo(ClaseHilo hilo) {
        esperando = false;
        hilo.notify();
        hilo.notifyAll();
    }

    public synchronized void semaforos() throws InterruptedException {
        Semaphore sem = new Semaphore(1);
        
        ClaseHilo hilo = new ClaseHilo(sem);
        hilo.start();
    }
    
    public void generadorThreadPool(int n) throws InterruptedException, ExecutionException{
        ExecutorService thp = Executors.newFixedThreadPool(n);
        ArrayList<Future<Integer>> resultados = new ArrayList<>();
        for(int i = 0; i < 100; i++){
            ClaseCallable c = new ClaseCallable();
            Future f = thp.submit(c);
            resultados.add(f);
        }
        
        for(Future f : resultados){
            System.out.println(f.get());
        }
        
    }
    
    public void rentrantLocks() throws InterruptedException{
        ReentrantLock mutex = new ReentrantLock();
        Condition colaBlanco = mutex.newCondition();
        Condition colaNegro = mutex.newCondition();
        
        mutex.lock();
        try {
            colaBlanco.await();
            colaNegro.await();
            colaBlanco.signal();
            colaNegro.signal();
            
        }finally{
            mutex.unlock();
        }
        
    }
    
    public void Servidor() throws RemoteException{
        Registry registro = LocateRegistry.createRegistry(2025);
        Remoto rem = new Remoto();
        registro.rebind("remoto", rem);
        
    }
    
    public void Cliente(){
        IRemoto rem = (IRemoto) Naming.lookup("rmi://localhost:1099/remoto");
    }

}
