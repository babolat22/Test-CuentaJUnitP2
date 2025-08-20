package assertnull;

import java.time.LocalDate;
import java.time.Month;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author juanj
 */
public class JJO_usuarioTest {
    static usuario usr;
    public JJO_usuarioTest() {
    }
    
    @BeforeClass
    public static void antesDeTodo() {
        usr = new usuario("Juanjo", 1212);
        System.out.println("TEST de usuario");
    }
    
    @AfterClass
    public static void despuesDeTodo() {
         System.out.println("Fin de las pruebas  "+ LocalDate.of(2020, Month.NOVEMBER, 13));
    }
    
    @Before
    public void antesDelTest() {
    }
    
    @After
    public void despuesDelTest() {
    }

    /**
     * Test of validarUsr method, of class usuario.
     */
    @Test
    public void testValidarPass() {
        System.out.println("validarPassword");
        int contra = 2222;
        boolean result = usr.validarPassword(contra);
       
        assertEquals(contra, usr.pass);
        assertTrue(result);
    }

    @Test
    public void testValidarEmail() {
      String email = "*****@*****.**";
      assertTrue(email.length() < 28);
      
    }
    @Test
    public void testCambioPass() {
        System.out.println("cambioPass");
        String newPass = "1234";
        usr.cambioPassword(newPass);
        assertEquals(1234, usr.pass);
        System.out.println("Nuevo Pass> "+usr.pass);
    }

    /**
     * Test of delay method, of class usuario.
     */
     @Test (timeout = 30)
    public void testDelay() throws InterruptedException{
        System.out.println("delay");
        int mili = 50;
        usr.delay(mili);
    }

    
    @Test
    public void testUsuariosDiferentes() {
        usuario usuario1 = new usuario("Juan", 123);
        usuario usuario2 = new usuario("Pepe", 678);
        System.out.println("UsuariosDiferentes? " + usuario1.usuariosDiferentes(usuario2));
        assertNotSame("Se trata del mismo usuario",usuario1,usuario2);  // msj en caso de error
       
    }
    
}
