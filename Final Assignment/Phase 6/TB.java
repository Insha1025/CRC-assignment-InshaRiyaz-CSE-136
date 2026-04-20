class TB {
    public static void main(String[] args) {
        int num = 5; // 101
        int n = 1;

        num = num ^ (1 << n);
        System.out.println("Result: " + num);
    }
}