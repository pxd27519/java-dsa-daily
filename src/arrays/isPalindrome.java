package arrays;

public class isPalindrome {
    public boolean isPalindrome(int n) {
        int revno = 0;
        int dup = 0;
        while (n > 0) {
            int ld = n % 10;
            revno = revno * 10 + ld;
            n = n / 10;
        }
        return dup == revno;
    }

        public static void main(String[] args) {
            int number = 4554; // Example number
            isPalindrome obj = new isPalindrome();
            if (obj.isPalindrome(number)) { // Check if the number is a palindrome
                System.out.println(number + " is a palindrome.");
            } else {
                System.out.println(number + " is not a palindrome.");
            }
        }
    }


