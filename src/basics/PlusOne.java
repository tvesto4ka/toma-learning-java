package basics;

public class PlusOne {
    public static int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0 ; i--) {
            digits[i] = digits[i] + 1;
            if (digits[i] < 10) {
                break;
            } else {
                digits[i] = 0;
            }
        }
        if (digits[0] == 0) {
            int[] newArray = new int[digits.length+1];
            newArray[0] = 1;
            for (int i = 1; i < newArray.length; i++) {
                newArray[i] = 0;
            }
            return newArray;
        }
        return digits;
    }

    private static void printDigits(int[] digits) {
        for (int digit : digits) {
            System.out.print(digit + ", ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] digits = new int[]{4,3,2,1};
        printDigits(digits);
        printDigits(plusOne(digits));
    }
}
