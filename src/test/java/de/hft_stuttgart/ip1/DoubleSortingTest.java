package de.hft_stuttgart.ip1;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Timeout(200)
@ExtendWith(TestResultLoggerExtension.class)
@TestMethodOrder(OrderAnnotation.class)
public class DoubleSortingTest {

    @Test
    @TestValue(2)
    @Order(1)
    void testDoubleSort1() {
        String[] oldValues = new String[]{"Acht", "Drei", "Eins", "Fünf", "Neun", "Null", "Sechs", "Sieben", "Vier", "Zehn", "Zwei"};
        String[] newValues = new String[]{"Null", "Eins", "Zwei", "Drei", "Vier", "Fünf", "Sechs", "Sieben", "Acht", "Neun", "Zehn"};
        Integer[] keys = new Integer[]{8, 3, 1, 5, 9, 0, 6, 7, 4, 10, 2};
        DoubleSorting.doubleSort(oldValues, keys, Integer::compare);
        assertTrue(isSorted(keys), "Keys not sorted");
        assertArrayEquals(oldValues, newValues, "Values not sorted");
    }

    @Test
    @TestValue(2)
    @Order(2)
    void testDoubleSort2() {
        Integer[] oldValues = new Integer[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        Integer[] newValues = new Integer[]{8, 3, 1, 5, 9, 0, 6, 7, 4, 10, 2};
        String[] keys = new String[]{"Null", "Eins", "Zwei", "Drei", "Vier", "Fünf", "Sechs", "Sieben", "Acht", "Neun", "Zehn"};
        DoubleSorting.doubleSort(oldValues, keys, CharSequence::compare);
        assertTrue(isSorted(keys), "Keys not sorted");
        assertArrayEquals(oldValues, newValues, "Values not sorted");
    }

    private <T extends Comparable> boolean isSorted(T[] values) {
        for (int i = 0; i < values.length-1; i++) {
            if (values[i].compareTo(values[i + 1]) > 0) {
                return false;
            }
        }
        return true;
    }
}
