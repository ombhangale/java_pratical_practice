import java.util.Scanner;
import java.util.Arrays;

/**
 * Consolidated Java Programs Collection
 * Contains all practical programs with proper naming and organization
 */

// =====================================================
// 1. Demo Program - Simple Console Output
// =====================================================
class Demo {
    public static void main(String[] args) {
        System.out.println("Here's our first program!");
        System.out.println("Never Stop Learning");
    }
}

// =====================================================
// 2. Arithmetic Operations - Basic Calculations
// =====================================================
class ArithmeticOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        System.out.println("Addition: " + (num1 + num2));
        System.out.println("Subtraction: " + (num1 - num2));
        System.out.println("Multiplication: " + (num1 * num2));

        if (num2 != 0) {
            System.out.println("Division: " + (num1 / num2));
        } else {
            System.out.println("Division: Cannot divide by zero");
        }

        sc.close();
    }
}

// =====================================================
// 3. Square Number - Command Line Arguments
// =====================================================
class SquareNumber {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please provide a number");
            return;
        }

        int num = Integer.parseInt(args[0]);
        int square = num * num;

        System.out.println("Square = " + square);
    }
}

// =====================================================
// 4. Welcome Student - Command Line Arguments
// =====================================================
class WelcomeStudent {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Please provide name and surname");
            return;
        }

        String name = args[0];
        String surname = args[1];

        System.out.println("Welcome " + name + " " + surname + "!");
    }
}

// =====================================================
// 5. Largest Number - Find Maximum from N Numbers
// =====================================================
class LargestNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter how many numbers: ");
        int n = sc.nextInt();

        int max = 0;

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter number " + i + ": ");
            int num = sc.nextInt();

            if (num > max) {
                max = num;
            }
        }

        System.out.println("Largest number = " + max);

        sc.close();
    }
}

// =====================================================
// 6. Recursion Example - Factorial & Fibonacci
// =====================================================
class RecursionExample {
    static int factorial(int n) {
        if (n == 0 || n == 1)
            return 1;
        return n * factorial(n - 1);
    }

    static int fibonacci(int n) {
        if (n == 0)
            return 0;
        if (n == 1)
            return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.println("Factorial = " + factorial(n));
        System.out.print("Fibonacci Series: ");
        for (int i = 0; i < n; i++) {
            System.out.print(fibonacci(i) + " ");
        }
        System.out.println();

        sc.close();
    }
}

// =====================================================
// 7. Matrix Multiplication
// =====================================================
class MatrixMultiplication {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows and columns of first matrix: ");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();

        System.out.print("Enter rows and columns of second matrix: ");
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();

        if (c1 != r2) {
            System.out.println("Matrix multiplication not possible");
            sc.close();
            return;
        }

        int[][] A = new int[r1][c1];
        int[][] B = new int[r2][c2];
        int[][] C = new int[r1][c2];

        System.out.println("Enter first matrix:");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                A[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter second matrix:");
        for (int i = 0; i < r2; i++) {
            for (int j = 0; j < c2; j++) {
                B[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                C[i][j] = 0;
                for (int k = 0; k < c1; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        System.out.println("Resultant Matrix:");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                System.out.print(C[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}

// =====================================================
// 8. Sort Names - String Sorting
// =====================================================
class SortNames {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of names: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] names = new String[n];

        System.out.println("Enter names:");
        for (int i = 0; i < n; i++) {
            names[i] = sc.nextLine();
        }

        Arrays.sort(names);

        System.out.println("Names in ascending order:");
        for (String name : names) {
            System.out.println(name);
        }

        sc.close();
    }
}

// =====================================================
// 9. Palindrome Check - String Validation
// =====================================================
class PalindromeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        String rev = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            rev = rev + str.charAt(i);
        }

        if (str.equals(rev)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }

        sc.close();
    }
}

// =====================================================
// 10. Reverse Array - Array Reversal
// =====================================================
class ReverseArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Elements in reverse order:");
        for (int i = n - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}

// =====================================================
// 11. Text Counter - Count Characters, Words, Lines
// =====================================================
class TextCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter text (type 'END' to finish):");

        int charCount = 0;
        int wordCount = 0;
        int lineCount = 0;

        while (true) {
            String line = sc.nextLine();

            if (line.equals("END")) {
                break;
            }

            lineCount++;
            charCount += line.length();

            String[] words = line.trim().split("\\s+");
            if (!line.trim().isEmpty()) {
                wordCount += words.length;
            }
        }

        System.out.println("Number of characters = " + charCount);
        System.out.println("Number of words = " + wordCount);
        System.out.println("Number of lines = " + lineCount);

        sc.close();
    }
}
