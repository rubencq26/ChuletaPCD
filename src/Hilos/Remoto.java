/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Hilos;

import IRemota.IRemoto;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 *
 * @author rubco
 */
public class Remoto extends UnicastRemoteObject implements IRemoto{
    
    public Remoto() throws RemoteException{
        super();
    }
    

    @Override
    public void funcion() throws RemoteException {
        System.out.println("Holi que holi");
    }
    
}
