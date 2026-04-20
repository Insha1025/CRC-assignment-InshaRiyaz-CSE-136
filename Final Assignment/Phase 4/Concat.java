class Concat {
    public static void main(String[] args) {
        String s1 = "Hello ";
        String s2 = "World";

        char[] a = s1.toCharArray();
        char[] b = s2.toCharArray();
        char[] c = new char[a.length + b.length];

        int i = 0;
        for(char ch : a) c[i++] = ch;
        for(char ch : b) c[i++] = ch;

        System.out.println(new String(c));
    }
}