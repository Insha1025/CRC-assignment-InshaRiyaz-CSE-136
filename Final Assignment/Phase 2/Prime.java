class Prime {
    public static void main(String[] args) {
        int n = 7;
        boolean isPrime = true;

        for(int i = 2; i <= n/2; i++) {
            if(n % i == 0) {
                isPrime = false;
                break;
            }
        }

        System.out.println(isPrime ? "Number is Prime" : "Number is Not Prime");
    }
}