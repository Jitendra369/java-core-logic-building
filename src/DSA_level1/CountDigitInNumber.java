package DSA_level1;

public class CountDigitInNumber {
    public static void main(String[] args) {
        int digit= 235145;
        System.out.println(digit / 10); // remove the last digit
        System.out.println(digit % 10); // get the last digit

        int count = 0;
        while (digit > 0){
            count++;
            digit = digit / 10;

            System.out.println("current digit value "+ digit);
        }
        System.out.println("total digits present is "+ count);
    }
}
