/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package assertnull;

/**
 *
 * @author juanj
 */
public class usuario {
    String user, email;
    int pass;

    public usuario(String user, int pass) {
        this.user = user;
        this.pass = pass;
    }

    public usuario() {     }
    
    public boolean validarPassword(int contra){
        return this.pass == contra;
    }
    public void cambioPassword(String newPass){
         this.pass =(Integer.parseInt(newPass));
    }
    public void delay(int mili){
        try {
            Thread.sleep(mili);
            System.out.println("Operacion sin delay");
        } catch (InterruptedException ex) {
            System.out.println("Tiempo de espera excedido...!! "+mili+" milisegundos");
        } 
    }
    public boolean usuariosDiferentes(usuario u2){
        return this.equals(u2);
    }
  
}
