package com.semanticsquare.arrays;

public class ThreeDimensionalArrays {
    public static void main(String[] args) {
        // 3D array in Java is an array of 2D arrays: [layer][row][column].
        int[][][] my3DArray = new int[][][]{
                {
                        {1, 2, 3},
                        {4, 5, 6}
                },
                {
                        {7, 8, 9},
                        {10, 11, 12}
                }
        };

        // Length checks at each dimension.
        System.out.println("my3DArray.length (layers): " + my3DArray.length);
        System.out.println("my3DArray[0].length (rows in layer 0): " + my3DArray[0].length);
        System.out.println("my3DArray[0][0].length (cols in row 0): " + my3DArray[0][0].length);

        // Access with [layer][row][column], all zero-based.
        System.out.println("my3DArray[1][0][2]: " + my3DArray[1][0][2]); // 9

        System.out.println("Formatted my3DArray:");
        print3DArray(my3DArray);

        // Alternative: create by size, then fill with loops for many values.
        int layers = 2;
        int rows = 2;
        int cols = 3;
        int[][][] generated = new int[layers][rows][cols];

        int value = 1;
        for (int i = 0; i < layers; i++) {
            for (int j = 0; j < rows; j++) {
                for (int k = 0; k < cols; k++) {
                    generated[i][j][k] = value++;
                }
            }
        }

        System.out.println("generated[1][1][2]: " + generated[1][1][2]); // 12
    }

    static void print3DArray(int[][][] data) {
        if (data == null) {
            System.out.println("null");
            return;
        }

        for (int i = 0; i < data.length; i++) {
            if (data[i] == null) {
                System.out.println("Layer " + i + ": null");
                continue;
            }

            System.out.println("Layer " + i + ":");
            for (int j = 0; j < data[i].length; j++) {
                if (data[i][j] == null) {
                    System.out.println("null row");
                    continue;
                }
                for (int k = 0; k < data[i][j].length; k++) {
                    System.out.printf("%4d", data[i][j][k]);
                }
                System.out.println();
            }
        }
    }
}

