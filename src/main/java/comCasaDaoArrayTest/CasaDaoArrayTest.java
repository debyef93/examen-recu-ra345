package comCasaDaoArrayTest;

public class CasaDaoArrayTest {
	import org.junit.jupiter.api.BeforeEach;
	import org.junit.jupiter.api.Test;
	import static org.junit.jupiter.api.Assertions.*;

	class CasaDaoArrayTest {

	    private CasaDaoArray casaDao;

	    @BeforeEach
	    void setUp() {
	        casaDao = new CasaDaoArray();
	    }

	    @Test
	    void testObtenerCasaPorNombreExistente() {
	        Casa resultado = casaDao.obtenerCasaPorNombre("Gryffindor");
	        assertNotNull(resultado);
	        assertEquals("Gryffindor", resultado.getNombre());
	    }

	    @Test
	    void testObtenerCasaPorNombreInsensibleMayusculas() {
	        Casa resultado1 = casaDao.obtenerCasaPorNombre("Gryffindor");
	        Casa resultado2 = casaDao.obtenerCasaPorNombre("gryffindor");
	        assertNotNull(resultado2);
	        assertEquals(resultado1.getIdentificador(), resultado2.getIdentificador());
	    }

	    @Test
	    void testObtenerCasaPorNombreNoExistente() {
	        Casa resultado = casaDao.obtenerCasaPorNombre("Hufflepuff123");
	        assertNull(resultado);
	    }
	}

