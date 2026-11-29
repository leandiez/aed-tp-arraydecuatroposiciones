package aed.tp2;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TrieTest {

    @Test
    void trieVacio() {
        Trie<Integer> trie = new Trie<>();
        assertFalse(trie.buscar("Promo"));
        assertNull(trie.obtener("Promo"));
    }

    @Test
    void insertarBuscarYObtener() {
        Trie<String> trie = new Trie<>();
        trie.insertar("BancoProvincia", "DescProv");

        assertTrue(trie.buscar("BancoProvincia"));
        assertEquals("DescProv", trie.obtener("BancoProvincia"));
        assertFalse(trie.buscar("Banco")); // prefijo no marcado como fin de palabra
        assertNull(trie.obtener("Banco"));
        assertFalse(trie.buscar("BancoSantander"));
    }

    @Test
    void sobrescribirValor() {
        Trie<Integer> trie = new Trie<>();
        trie.insertar("Promo", 10);
        trie.insertar("Promo", 20);

        assertEquals(20, trie.obtener("Promo"));
    }

    @Test
    void eliminarCasoBase() {
        Trie<Integer> trie = new Trie<>();
        trie.insertar("Sol", 1);
        trie.eliminar("Sol");

        assertFalse(trie.buscar("Sol"));
        assertNull(trie.obtener("Sol"));

        // Eliminar algo que no existe no debe fallar
        assertDoesNotThrow(() -> trie.eliminar("Inexistente"));
    }

    @Test
    void eliminarSinAfectarPrefijos() {
        Trie<Integer> trie = new Trie<>();
        trie.insertar("Sol", 1);
        trie.insertar("Soleado", 2);

        trie.eliminar("Sol");
        assertFalse(trie.buscar("Sol"));
        assertTrue(trie.buscar("Soleado"));
        assertEquals(2, trie.obtener("Soleado"));

        trie.insertar("Sol", 1);
        trie.eliminar("Soleado");
        assertFalse(trie.buscar("Soleado"));
        assertTrue(trie.buscar("Sol"));
    }
}