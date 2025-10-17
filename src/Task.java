public class Task {
    public static int val;
        public static void main(String[] args) {
            int val1 = 20;
            int val2 = 40;

            int div = val2 / val1;
            int sub = val2 - val1;
            int mul = val1 * val2;
            int add = val1 + val2;

            System.out.println("division: " + div + " subtract: " + sub + " multiply: " + mul + " Addition " + add);

            int checkEvenAndOddNum = 3;

            if(val % 2 == 0) {
                System.out.println(checkEvenAndOddNum  + " is even number");
                return;
            }
            System.out.println(checkEvenAndOddNum  + " is odd number");


        }

}
