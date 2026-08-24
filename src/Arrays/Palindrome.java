package Arrays;

public class Palindrome {

    static void palindrome(int n) {
        int temp = n;
        int rev = 0;

        while (n > 0) {
            int rem = n % 10;
            rev = rev * 10 + rem;
            n = n / 10;
        }

        if (temp == rev)
            System.out.println("Palindrome Number");
        else
            System.out.println("Not a Palindrome Number");
    }

    public static void main(String[] args) {
        palindrome(767667);
    }
}
