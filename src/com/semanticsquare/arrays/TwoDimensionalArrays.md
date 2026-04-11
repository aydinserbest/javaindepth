# TwoDimensionalArrays - Quick Summary

## 1) Core idea
- In Java, a 2D array (`int[][]`) is an **array of arrays**.
- Outer array stores rows.
- Each inner array stores columns.

Example:
```java
int[][] my2DArray = {
    {9, 11, 2, 5},
    {4, 4, 6, 7},
    {1, 3, 8, 10}
};
```

## 2) Length rules
- `my2DArray.length` -> number of rows
- `my2DArray[0].length` -> number of columns in row 0
- `my2DArray[row][col]` -> element access (zero-based index)

Example:
- `my2DArray[1][3]` -> `7`

## 3) Initialize styles
- **Literal initialize**: best for small, fixed data.
  - `int[][] a = {{1,2},{3,4}};`
- **Fixed size + assign later**: when size is known but values come later.
  - `int[][] a = new int[2][3];`
- **Ragged/Jagged array**: row sizes can be different.
  - `int[][] a = new int[3][];`
- **Loop-based fill**: best for many elements (e.g., 20-50+) or formula-based data.

## 4) When to use which
- Small and readable constant data -> literal style
- Data loaded later -> fixed-size then assign
- Uneven row lengths -> ragged style
- Repetitive/calculated values -> nested `for` loops

## 5) Important note
- For `int`, default value is `0` in array elements.
- Indexes start at `0`; out-of-range access throws `ArrayIndexOutOfBoundsException`.

