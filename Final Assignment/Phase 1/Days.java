class Days {
    public static void main(String[] args) {
        int days = 500;

        int years = days / 365;
        int remDays = days % 365;

        int weeks = remDays / 7;
        int d = remDays % 7;

        System.out.println("Years: " + years);
        System.out.println("Weeks: " + weeks);
        System.out.println("Days: " + d);
    }
}