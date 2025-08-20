package assertnull;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;

/**
 *
 * @author juanj
 */
@RunWith(value=Parameterized.class)
public class parameterCuentaTest{
    static double monto;
    static double esperado;
    static cuenta cta = new cuenta();
    
    public parameterCuentaTest(double monto, cuenta c, double espected) {
        this.monto=monto;
        this.cta=c;
        esperado = espected;
    }
    
    @Parameters
    public static Iterable<Object[]> tomarDatos (){
       return Arrays.asList(new Object[][]{
               {500,cta,1500.0},{300.5,cta, 3333},{9999,cta, 2000.0}
        });
    }
    @BeforeClass
    public static void setUpClass() {
          System.out.println("TESTEANDO VARIOS RETIROS");
    }
    
    @AfterClass
    public static void tearDownClass() {
        System.out.println("Operacion terminada");
    }
    
    @Before
    public void setUp() {
        System.out.println("intentamos...");
    }
    
    @After
    public void tearDown() {
        System.out.println("Saldo final..." + cta.saldo);
    }

    /**
     * Test of sumar method, of class calculador.
     * @throws java.lang.Exception
     */
    @Test
    public void testRetirarDinero() throws Exception {

        assertEquals(esperado, cta.retirarDinero(monto), 0.0001);
      
    }
}