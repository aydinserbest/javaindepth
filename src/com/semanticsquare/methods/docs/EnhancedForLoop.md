# Java Enhanced For-Loop (`for-each`) Quick Guide

---

## 1) What Does **Enhanced** Mean?

In Java, **enhanced** means **improved** or **simplified**.

So an **enhanced for-loop** is a simpler version of the traditional `for` loop when you only want to visit each element in an array or collection.

It is also commonly called a **for-each loop**.

---

## 2) Basic Syntax

```java
for (elementType variableName : arrayOrCollection) {
    // use variableName
}
```

### Example

```java
int[] numbers = {1, 2, 3, 4, 5};

for (int num : numbers) {
    System.out.println(num);
}
```

### Output

```text
1
2
3
4
5
```

---

## 3) How to Read This Line

```java
for (int num : arr)
```

Read it like this:

> "For each `int` value inside `arr`, put that value into `num` and run the loop body."

### Parts

| Part | Meaning |
|---|---|
| `int` | the type of each element |
| `num` | the temporary variable for the current element |
| `:` | means “from” / “inside” |
| `arr` | the array being traversed |

---

## 4) Example from `Demo2.searchNumber`

```java
static boolean searchNumber(int[] arr, int target) {
    for (int num : arr) {
        if (num == target) {
            return true;
        }
    }
    return false;
}
```

### Step-by-step meaning

- `arr` is the array to search in
- `target` is the number we want to find
- `for (int num : arr)` visits each number in the array one by one
- `if (num == target)` checks whether the current number matches the target
- `return true` stops the method immediately when a match is found
- `return false` runs only if the loop finishes without finding the target

### Example call

```java
boolean foundNumber = searchNumber(new int[]{1, 2, 3, 4, 5}, 3);
System.out.println(foundNumber);
```

### Output

```text
true
```

---

## 5) Traditional `for` vs Enhanced `for`

### Traditional `for`

```java
int[] arr = {1, 2, 3, 4, 5};

for (int i = 0; i < arr.length; i++) {
    System.out.println(arr[i]);
}
```

### Enhanced `for`

```java
int[] arr = {1, 2, 3, 4, 5};

for (int num : arr) {
    System.out.println(num);
}
```

### Difference

| Loop type | Best when... |
|---|---|
| Traditional `for` | you need the index (`i`) |
| Enhanced `for` | you only need the values |

---

## 6) Why Use the Enhanced For-Loop?

### Advantages

- shorter and cleaner syntax
- easier to read
- no index variable needed
- less chance of index mistakes

### Good use case

Use it when you only want to:
- read values
- print values
- search for a value
- calculate totals

---

## 7) Limitations

The enhanced for-loop is not the best choice when you need:

- the current index
- to move forward/backward manually
- to skip by custom steps like `i += 2`
- to replace elements by index directly

### Example: index is not available directly

```java
for (int num : arr) {
    System.out.println(num);
    // There is no i variable here.
}
```

If you need the index, use the traditional `for` loop.

---

## 8) Another Example with Strings

```java
String[] names = {"Alice", "Bob", "Charlie"};

for (String name : names) {
    System.out.println(name);
}
```

### Output

```text
Alice
Bob
Charlie
```

---

## 9) Quick Summary

- **Enhanced for-loop** means a simpler, more readable loop
- It is also called a **for-each loop**
- It is best when you want to visit each element one by one
- It works very well for searching, printing, and reading values
- If you need an index, prefer the traditional `for` loop

---

## 10) Short Memory Tip

```java
for (int num : arr)
```

Think of it as:

> "For each number in the array, do something with that number."

