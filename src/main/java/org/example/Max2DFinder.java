package org.example;

public class Max2DFinder {
    public static <T extends  Comparable<T>> T findMax(T[][] array) {
        if (array == null || array.length == 0 || array[0].length == 0) {
            throw new IllegalArgumentException("Массив не должен быть пустым");
        }

        T max = array[0][0];

        for (T[] row : array) {
            for (T element : row) {
                if (element != null && element.compareTo(max) > 0) {
                    max = element;
                }
            }
        }
        return max;
    }
}
