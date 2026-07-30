package arrays;

public class ReverseANumber {
        public int reverseNumber(int n) {
            int revno=0;
            while (n>0){
                int last_digit= n%10;
                revno= revno*10+ last_digit;
                n=n/10;
            }
            return revno;
        }

    public static void main(String[] args) {
        ReverseANumber obj = new ReverseANumber();
        int result = obj.reverseNumber(12345);
        System.out.println("Reversed number: " + result);
    }
}
