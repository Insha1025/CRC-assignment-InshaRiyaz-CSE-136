class CC {
    public static void main(String[] args) {
        String str = "Hello 123 World";

        int v=0, c=0, d=0, s=0;

        for(char ch : str.toCharArray()) {
            if(Character.isDigit(ch)) d++;
            else if(ch == ' ') s++;
            else if("aeiouAEIOU".indexOf(ch) != -1) v++;
            else if(Character.isLetter(ch)) c++;
        }

        System.out.println("Vowels: " + v);
        System.out.println("Consonants: " + c);
        System.out.println("Digits: " + d);
        System.out.println("Spaces: " + s);
    }
}