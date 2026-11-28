package aed.tp2;

import aed.tp2.Heaps.Heap;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Comparator; // Este comparador es de la interfaz de java

public class HeapTests {

    private class PorOrden implements Comparator<Integer> {
        // Creo este Comparador para probar el HEAP
        @Override
        public int compare(Integer N1, Integer N2) {
            return Integer.compare(N1, N2);
        }
    }

    private Heap<Integer> heap;

    @BeforeEach
    void setUp() {
        heap = new Heap<Integer>(new PorOrden());
    }

    @Test
    void testsHeap() {
        assertNotNull(heap);
        heap.agregar(5);
        heap.agregar(10);
        heap.agregar(17);
        heap.agregar(23);
        heap.agregar(-1);
        assertEquals(5, heap.size());
        Integer valor = heap.getSinQuitar();
        assertEquals(valor, 23);
        assertEquals(5, heap.size());
        heap.eliminarHeap(10);
        assertEquals(4, heap.size());
        Integer valor1 = heap.get();
        Integer valor2 = heap.get();
        Integer valor3 = heap.get();
        Integer valor4 = heap.get();
        assertEquals(0, heap.size());
        assertEquals(23, valor1);
        assertEquals(17, valor2);
        assertEquals(5, valor3);
        assertEquals(-1, valor4);
    }

}