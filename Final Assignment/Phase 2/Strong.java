class Strong {
    public static void main(String[] args) {
        int n = 145, temp = n, sum = 0;

        while(n > 0) {
            int d = n % 10;
            int fact = 1;

            for(int i = 1; i <= d; i++)
                fact *= i;

            sum += fact;
            n /= 10;
        }

        System.out.println(temp == sum ? "Number is Strong" : "Number is Not Strong");
    }
}