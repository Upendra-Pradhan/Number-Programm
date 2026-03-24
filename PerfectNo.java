//package Com.My_Package.java.Number;
//
//public class PerfectNo {
//
//    public static boolean check(int num) {
//
//        if (num <= 1) {
//            return false;
//        }
//
//        int sum = 0;
//
//        for (int i = 1; i <= num / 2; i++) {
//            if (num % i == 0) {
//                sum += i;  // add divisor
//            }
//        }
//
//        return sum == num;  // check if sum equals number
//    }
//
//    public static void main(String[] args) {
//
//        int num = 28; // example
//
//        if (check(num)) {
//            System.out.println("Perfect Number");
//        } else {
//            System.err.println("Not Perfect Number");
//        }
//    }
//}

package Com.My_Package.java.Number;

public class PerfectNo {

    public static boolean check(int num) {

        if (num <= 0) {
            return false;   // Perfect numbers are positive
        }

        int sum = 0;

        for (int i = 1; i <= num / 2; i++) {  // divisors always <= num/2
            if (num % i == 0) {
                sum += i;
            }
        }

        return sum == num;  // if sum of divisors equals number
    }

    public static void main(String[] args) {

        int num = 98; // example

        if (check(num)) {
            System.out.println("Given number is Perfect Number");
        } else {
            System.out.println("Given number is Not Perfect Number");
        }
    }
}

