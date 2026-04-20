class CB {
    public static void main(String[] args) {
        int num = 5; // 101
        int n = 1;

        if((num & (1 << n)) != 0)
            System.out.println("Bit is set");
        else
            System.out.println("Not set");
    }
}