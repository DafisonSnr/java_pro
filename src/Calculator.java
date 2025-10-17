

public class Calculator {
    int v1;
    int v2;
    Calculator(int n1, int n2) {
        v1 = n1;
        v2 = n2;

    }

    Calculator() {

    }
    public int multiply() {
        return v1 * v2;
    }

    public int add(int num1, int num2) {
        return num1 + num2;
    }

    public int sub(int num1, int num2) {
        return num1 - num2;
    }

    public int divide(int num1, int num2) {
        return num1 / num2;
    }

    public int sum(int[] arr) {
        int sum = 0;
        for (int j : arr) {
            sum += j;

        }

        return sum;
    }


}
