package Com.My_Package.java.Number;

public class FluomNO {
    public static void main(String[] args) {
        int num = 56;
        int temp = num;       // store original number
        int product = 1, sum = 0, last = 0;

        while(num != 0) {
            last = num % 10;
            sum = sum + last;
            product = product * last;
            num = num / 10;
        }

        if(sum == product) {
            System.out.println(temp + " is a Fluom/Zyllum number");
        } else {
            System.out.println(temp + " is NOT a Fluom/Zyllum number");
        }
    }
}

