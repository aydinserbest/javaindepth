# ThreeDimensionalArrays - Quick Summary

## 1) Core idea
- A 3D array in Java (`int[][][]`) is an **array of 2D arrays**.
- Access order is: `[layer][row][column]`.
- All indexes are zero-based.

Example shape:
- `2 layers x 2 rows x 3 columns`

## 2) Length rules
For `int[][][] my3DArray`:
- `my3DArray.length` -> number of layers
- `my3DArray[0].length` -> number of rows in layer 0
- `my3DArray[0][0].length` -> number of columns in row 0

## 3) Access rule
- `my3DArray[layer][row][column]`
- Example: `my3DArray[1][0][2]` -> value in 2nd layer, 1st row, 3rd column

## 4) Initialize styles
- **Literal initialize** (small/fixed data):
  - `int[][][] a = {{{1,2},{3,4}}, {{5,6},{7,8}}};`
- **Fixed size first, fill later**:
  - `int[][][] a = new int[layers][rows][cols];`
- **Loop-based fill** (many/repetitive values):
  - use 3 nested `for` loops

## 5) When to use which
- Small and constant dataset -> literal style
- Size known, values come later -> fixed-size then assign
- Pattern/formula generated values -> nested loops

## 6) Important notes
- Default value of `int` array elements is `0`.
- Invalid index access throws `ArrayIndexOutOfBoundsException`.
- If inner arrays are uneven or null, check each dimension before access.

