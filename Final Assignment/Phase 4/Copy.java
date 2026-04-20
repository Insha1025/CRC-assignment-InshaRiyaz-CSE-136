class Copy {
    public static void main(String[] args) {
        String s1 = "Hello";
        char[] arr = s1.toCharArray();
        char[] copy = new char[arr.length];

        for(int i = 0; i < arr.length; i++)
            copy[i] = arr[i];

        String s2 = new String(copy);
        System.out.println("Copied: " + s2);
    }
}