package DSA_level1;

public class DigitlOfNumber {
    public static void main(String[] args) {
        int nunber = 12545214;

        int temp = nunber;

        int numberCount = 0;
        while(temp != 0){
            temp = temp / 10;
            numberCount++;
        }
        System.out.println("total digit is "+ numberCount);
        int divisor = (int) Math.pow(10, numberCount - 1);
        System.out.println("power" + divisor);

        while (divisor != 0){
            int num = nunber / divisor; // remove 1st digit from number
            System.out.println(num);
            nunber = nunber % divisor;
            divisor = divisor / 10;
            System.out.println("divisor "+ divisor);

        }

    }
}
