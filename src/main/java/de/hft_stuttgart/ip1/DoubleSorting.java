package de.hft_stuttgart.ip1;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;

public class DoubleSorting {
   record Pair<V, K>(V value, K key)    {

    }
    //sdfgsfdg
    /**
     * Double sorting means to sort an array A according to values sorting key
     * given in array B compared by values given comparator C. You may use
     * Arrays.sort() on either sequence or instances of some class that you add
     * to this class internally.
     * @param values Array of items to be sorted, may be changed
     * @param keys Array of items serving as values key, may be changed
     * @param comparator Comparator for Array keys.
     * @throws IllegalArgumentException unless both arrays contain the same
     * number of arguments.
     */
    public static <S, T> void doubleSort(S[] values, T[] keys, Comparator<T> comparator) {
        // This is your homework

        if (values.length != keys.length) {
            throw new IllegalArgumentException("Die beide Array sollen gleiche Länge haben !");
        }

        Pair<S, T>[] pairs = new Pair[values.length];
        for (int i = 0; i < values.length; i++) {
            // ich speichere hier die Werte im Array durch die Keys
            //mit new meine ich ein neuer Paar im Array
            pairs[i] = new Pair<>(values[i], keys[i]);
        }

        Arrays.sort(pairs, Comparator.comparing(Pair::key, comparator));

    }

}


