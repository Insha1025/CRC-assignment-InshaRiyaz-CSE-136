class Palindrome{
    public static void main(String[] args) {
        int n = 121, temp = n, rev = 0;

        while(n > 0) {
            int div = n % 10;
            rev = rev * 10 + div;
            n =n/10;
        }

        System.out.println(temp == rev ? "Number is Palindrome" : "Number is Not Palindrome");
    }
}