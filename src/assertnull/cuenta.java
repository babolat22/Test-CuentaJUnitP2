package assertnull;

import java.util.Scanner;

/**
 *
 * @author juanj
 */
public class cuenta {
    int nroCuenta;
    double saldo=2000;
    public double retirarDinero(double monto) throws Exception{
        if (monto>saldo) {
            throw new Exception("OJO! No hay saldo suficiente.");
        }else
            this.saldo-=monto;
        return saldo;
    }
    public void depositarDinero(cuenta c, double monto){
        c.saldo += monto;
    }
    public void transferirDinero(cuenta c2, double monto) throws Exception{
        this.retirarDinero(monto);
        depositarDinero(c2, monto);
    }
    public cuenta(int nroCuenta, double saldo) {
        this.nroCuenta = nroCuenta;
        this.saldo = saldo;
    }
    public cuenta(){}
    public boolean tieneSaldo() {  return saldo>0;  }  
    public boolean CuentasDiferentes(cuenta c2){
        return this.equals(c2);
    }
     public double convertirMoneda(String cotizacion){
        return this.saldo/=(Integer.parseInt(cotizacion));
    }
    public void OperacionTildada(int mili){
        try {
            Thread.sleep(mili);
            System.out.println("El tiempo operacion es coherente");
        } catch (InterruptedException ex) {
            System.out.println("Tiempo de espera excedido...!! "+mili+" milisegundos");
        } } }