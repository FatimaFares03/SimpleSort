package de.hft_stuttgart.ip1;

import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

@Timeout(200)
@ExtendWith(TestResultLoggerExtension.class)
@TestMethodOrder(OrderAnnotation.class)
public class SimpleSortingTest {
    static List<Integer[]> results;

    @Test
    @TestValue(3)
    @Order(1)
    void testBubbleSort() {
        final Integer [] dataBubble = new Integer[] {3, 8, 1, 6, 5, 4, 7, 2, 9, 0};
        final Integer [] [] bubbleResult = new Integer[][] {
                {3, 1, 6, 5, 4, 7, 2, 8, 0, 9},
                {1, 3, 5, 4, 6, 2, 7, 0, 8, 9},
                {1, 3, 4, 5, 2, 6, 0, 7, 8, 9},
                {1, 3, 4, 2, 5, 0, 6, 7, 8, 9},
                {1, 3, 2, 4, 0, 5, 6, 7, 8, 9},
                {1, 2, 3, 0, 4, 5, 6, 7, 8, 9},
                {1, 2, 0, 3, 4, 5, 6, 7, 8, 9},
                {1, 0, 2, 3, 4, 5, 6, 7, 8, 9},
                {0, 1, 2, 3, 4, 5, 6, 7, 8, 9},
                {0, 1, 2, 3, 4, 5, 6, 7, 8, 9},
        };
        results = new ArrayList<>();
        SimpleSorting.bubbleSort(dataBubble, Integer::compareTo, SimpleSortingTest::output);
        for (int i = 0; i < bubbleResult.length; i++) {
            final int j = i;
            assertArrayEquals(results.get(i), bubbleResult[i], () ->
                    "Results: " + Arrays.toString(results.get(j)) + " Expected: " + Arrays.toString(bubbleResult[j]));
        }
    }

    @Test
    @TestValue(3)
    @Order(2)
    void testInsertSort() {
        Integer [] dataInsert = new Integer[] {3, 8, 1, 6, 5, 4, 7, 2, 9, 0};
        Integer [] [] insertResult = new Integer[][] {
                {3, 8, 1, 6, 5, 4, 7, 2, 9, 0},
                {1, 3, 8, 6, 5, 4, 7, 2, 9, 0},
                {1, 3, 6, 8, 5, 4, 7, 2, 9, 0},
                {1, 3, 5, 6, 8, 4, 7, 2, 9, 0},
                {1, 3, 4, 5, 6, 8, 7, 2, 9, 0},
                {1, 3, 4, 5, 6, 7, 8, 2, 9, 0},
                {1, 2, 3, 4, 5, 6, 7, 8, 9, 0},
                {1, 2, 3, 4, 5, 6, 7, 8, 9, 0},
                {0, 1, 2, 3, 4, 5, 6, 7, 8, 9},
        };
        results = new ArrayList<>();
        SimpleSorting.insertSort(dataInsert, Integer::compareTo, SimpleSortingTest::output);
        for (int i = 0; i < insertResult.length; i++) {
            final int j = i;
            assertArrayEquals(results.get(i), insertResult[i], () ->
                    "Results: " + Arrays.toString(results.get(j)) + " Expected: " + Arrays.toString(insertResult[j]));
        }
    }

    @Test
    @TestValue(3)
    @Order(3)
    void testSelectSort() {
        Integer [] dataSelect = new Integer[] {3, 8, 1, 6, 5, 4, 7, 2, 9, 0};
        Integer [] [] selectResult = new Integer[][] {
                {0, 8, 1, 6, 5, 4, 7, 2, 9, 3},
                {0, 1, 8, 6, 5, 4, 7, 2, 9, 3},
                {0, 1, 2, 6, 5, 4, 7, 8, 9, 3},
                {0, 1, 2, 3, 5, 4, 7, 8, 9, 6},
                {0, 1, 2, 3, 4, 5, 7, 8, 9, 6},
                {0, 1, 2, 3, 4, 5, 7, 8, 9, 6},
                {0, 1, 2, 3, 4, 5, 6, 8, 9, 7},
                {0, 1, 2, 3, 4, 5, 6, 7, 9, 8},
                {0, 1, 2, 3, 4, 5, 6, 7, 8, 9},
        };
        results = new ArrayList<>();
        SimpleSorting.selectSort(dataSelect, Integer::compareTo, SimpleSortingTest::output);
        for (int i = 0; i < selectResult.length; i++) {
            final int j = i;
            assertArrayEquals(results.get(i), selectResult[i], () ->
                    "Results: " + Arrays.toString(results.get(j)) + " Expected: " + Arrays.toString(selectResult[j]));
        }
    }

    static void output(Integer[]data) {
        results.add(Arrays.copyOf(data, data.length));
    }
    static <T> void oldoutput(T[] data) {
        System.out.print("\033[2J");
        System.out.print("\033[H");
        if ( Number.class.isAssignableFrom(data.getClass().getComponentType()) ) {
            Number[] ndata = (Number[]) data;
            int maxData = Integer.MIN_VALUE;
            int minData = Integer.MAX_VALUE;
            for (int i = 0; i < data.length; i++) {
                maxData = Math.max(maxData, ndata[i].intValue());
                minData = Math.min(minData, ndata[i].intValue());
            }
            if ( minData > 0 ) {
                minData = 0;
            }
            if ( (maxData&1)!=0 ) {
                maxData++;
            }
            if ( (minData&1)!=0 ) {
                minData--;
            }
            for (int i = maxData; i>=minData; i-=2) {
                if ( i== 0 ) {
                    continue;
                }
                for (int j = 0; j < ndata.length; j++) {
                    if ( ndata[j].intValue() > 0 && ndata[j].intValue() >= i ) {
                        System.out.print("\u2588 ");
                    }
                    else if (ndata[j].intValue() > 0 && ndata[j].intValue() >= i-1) {
                        System.out.print("\u2584 ");
                    }
                }
                System.out.println();
            }
        }
        else {
            for (T item : data) {
                System.out.printf("%s%n", item.toString());
            }
        }
        System.out.printf("%n");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
