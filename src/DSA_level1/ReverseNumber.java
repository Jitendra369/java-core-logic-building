package DSA_level1;

public class ReverseNumber {
    public static void main(String[] args) {
        int digit = 8954745;

        int temp = digit;
        int count = 0 ;
        while(temp > 0){
            count++;
            temp = temp / 10;
        }
        System.out.println(count);
        int numberAdd = (int) Math.pow(10, count - 1);
        System.out.println(numberAdd);

        int reverseDigit = 0;
        while (digit > 0 ){
            int lastDigit = digit % 10;
            reverseDigit = reverseDigit + (lastDigit * numberAdd);
            numberAdd = numberAdd / 10;
            System.out.println("revese digit "+ reverseDigit);
            digit = digit / 10;
        }

        System.out.println("revers of the number "+ reverseDigit);
        reverseDigit();
    }

    // correct way
    public static void reverseDigit(){
        int digit = 8954745;
        int reverse = 0;
        while (digit > 0){
            int lastDigit = digit % 10;
            reverse = reverse * 10 + lastDigit;
            digit = digit / 10;
        }
        System.out.println("reverse number is "+ reverse);
    }

}
