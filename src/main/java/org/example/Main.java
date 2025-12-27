package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Integer[][] intMatrix = {
                {10,25, 8},
                {45,12, 67},
                {33,91, 5}
        };

        Integer maxInt = Max2DFinder.findMax(intMatrix);
        System.out.println("Максимальный элемент в матрице чисел: " + maxInt);

        String[][] stringMatrix = {
                {"apple", "banana"},
                {"kiwi", "mango", "orange"}
        };

        String maxString = Max2DFinder.findMax(stringMatrix);
        System.out.println("Максимальный элемент в матрице строк: " + maxString);

    }
}
