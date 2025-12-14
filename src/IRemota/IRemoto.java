/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package IRemota;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 *
 * @author rubco
 */
public interface IRemoto extends Remote{
    void funcion() throws RemoteException;
}
