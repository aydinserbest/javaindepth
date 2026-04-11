package com.semanticsquare.arrays;

public class TwoDimensionalArrays {
    public static void main(String[] args) {
        // 2D array in Java is "array of arrays": outer array = rows, inner arrays = columns.
        int[][] my2DArray = new int[][]{
                {9, 11, 2, 5},
                {4, 4, 6, 7},
                {1, 3, 8, 10}
        };

        // Outer length = row count.
        System.out.println("my2DArray.length: " + my2DArray.length);

        // Length of row 0 = column count in first row.
        System.out.println("my2DArray[0].length: " + my2DArray[0].length);

        // Access with [row][column], both zero-based.
        // row 1 => {4, 4, 6, 7}, column 3 => 7
        System.out.println("my2DArray[1][3]: " + my2DArray[1][3]);

        System.out.println("Formatted my2DArray:");
        print2DArray(my2DArray);

        // Alternative 1: declare fixed-size matrix, then assign values later.
        int[][] fixedSize = new int[2][3];
        // Default value of int elements is 0 until you assign.
        fixedSize[0][0] = 90;
        fixedSize[0][1] = 80;
        fixedSize[0][2] = 70;
        fixedSize[1][0] = 75;
        fixedSize[1][1] = 88;
        fixedSize[1][2] = 92;
        System.out.println("fixedSize[1][2]: " + fixedSize[1][2]);

        // Alternative 2: ragged (jagged) array, each row can have different length.
        int[][] ragged = new int[3][];
        ragged[0] = new int[]{10, 20};
        ragged[1] = new int[]{5, 15, 25};
        ragged[2] = new int[]{7};
        System.out.println("ragged row lengths: "
                + ragged[0].length + ", " + ragged[1].length + ", " + ragged[2].length);

        // Alternative 3: use loops when element count is large (e.g., 20-50+ values).
        int rows = 3;
        int cols = 4;
        int[][] multiplicationTable = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                multiplicationTable[i][j] = (i + 1) * (j + 1);
            }
        }

        // [2][3] means 3rd row, 4th column -> 3 * 4 = 12
        System.out.println("multiplicationTable[2][3]: " + multiplicationTable[2][3]);
    }

    static void print2DArray(int[][] data) {
        if (data == null) {
            System.out.println("null");
            return;
        }

        for (int i = 0; i < data.length; i++) {
            if (data[i] == null) {
                System.out.println("null row");
                continue;
            }
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%4d", data[i][j]);
            }
            System.out.println();
        }
    }
}
