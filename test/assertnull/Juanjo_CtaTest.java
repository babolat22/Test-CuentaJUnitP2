package assertnull;

import java.time.LocalDate;
import java.time.Month;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author juanj
 */
public class Juanjo_CtaTest {
    cuenta c3, micuenta;
    double saldoFinal;  // esperado
    public Juanjo_CtaTest() {
    }
    
    @BeforeClass
    public static void antesDeTodo() { 
        System.out.println("Fecha de transaccion "+ LocalDate.of(2020, Month.NOVEMBER, 13));
    }
    
    @AfterClass
    public static void despuesDeTodo() {   
        System.out.println("FIN de la transaccion ");
    }
    
    @Before
    public void antesDelTest() {
       c3= new cuenta();
       micuenta = new cuenta();
    }
    
    @After
    public void despuesDelTest() {
        System.out.println("La cuenta quedo con "+ micuenta.saldo);
    }

    /**
     * Test of retirarDinero method, of class cuenta.
     * @throws java.lang.Exception
     */
    @Test
    public void testCuentaConSaldo(){
        System.out.println("-HABEMUS SALDO !!");
        assertTrue(micuenta.tieneSaldo());  
    }
    @Test
    public void testRetirarExito() throws Exception {
        System.out.println("-Retiro con exito...");
        double monto = 1000.0;
        assertEquals(1000.0,  micuenta.retirarDinero(monto), 0.0001);
    }
        
    @Test(expected = Exception.class) // sin esto falla, pero igual no permite el retiro de monto
    public void testRetirarFallo() throws Exception {
        System.out.println("-Intento retirar Dinero mayor al saldo...");
        double monto = 9000.0;
        micuenta.retirarDinero(monto);  // lanza la exeption, es EXITO
    }
    /**
     * Test of depositarDinero method, of class cuenta.
     */
    @Test
    public void testDepositarDinero() {
        System.out.println("-Depositar Dinero-");
        double monto = 200.0;
        saldoFinal = 2200.0;
        assertNotNull("La CUENTA es null!",micuenta); // o assertNotNull(micuenta);  
        micuenta.depositarDinero(micuenta, monto);
        assertEquals(saldoFinal, micuenta.saldo, 0.2);
    }

    /**
     * Test of transferirDinero method, of class cuenta.
     */
    @Test
    public void testTransferirCuentaNoNula() throws Exception {
        System.out.println("-Transferir Dinero-");
        cuenta c2 = new cuenta(12,5000); //null;//
        double monto = 500.0;
        assertNotNull("La CUENTA no es null!",c2);  
        micuenta.transferirDinero(c2, monto);
        
    }
    @Test
    public void testTransferenciaExitosa() throws Exception {
        System.out.println(" Transferencia EXITOSA! ");
        double monto = 500.0;
        micuenta.transferirDinero(c3, monto);
        assertEquals(1500.0, micuenta.saldo, 0.2);
        assertEquals(2500.0, c3.saldo, 0.2);
        System.out.println("SE DEPOSITARON "+monto+" a la cuenta c3. Saldo: "+ c3.saldo);
    }
    @Test
    public void testCuentasDiferentes(){
       // cuenta caux = new cuenta();
        System.out.println("Son Iguales? " + micuenta.CuentasDiferentes(c3));
        assertNotSame("SON la MISMA cuenta!! origen y destino",micuenta,micuenta);  // msj en caso de error
    }
    
    @Test
    public void testCuentasIguales(){
        assertSame("Las cuentas son diferentes",micuenta,c3); // msj en caso de error
    }
    
    @Test (timeout = 60)
    public void testOperacionTildada1() throws InterruptedException{
       micuenta.OperacionTildada(50);
    }
    @Test (timeout = 60)
    public void testOperacionTildada2() throws InterruptedException{
        micuenta.OperacionTildada(100);
    }
    @Test
    public void testSiempreFalla() {
        fail("Fallo de caja.");
    }
    @Test
    public void testDolarMEP() throws Exception{
        System.out.println("La cotizacion del dia es 300");
       // micuenta.convertirMoneda("300");
        micuenta.convertirMoneda("300 U$S");
    }
        
 }