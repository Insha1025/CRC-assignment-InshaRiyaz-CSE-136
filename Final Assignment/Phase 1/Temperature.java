class Temperature {
    public static void main(String[] args) {
        double c = 25;  
        double f;

        f = (c * 9/5) + 32;
        System.out.println("Celsius to Fahrenheit: " + f);

        double f2 = 77;
        double c2 = (f2 - 32) * 5/9;
        System.out.println("Fahrenheit to Celsius: " + c2);
    }
}