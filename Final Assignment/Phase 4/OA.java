class OA {
    public static void main(String[] args) {
        String str = "H3llo@123";

        String result = "";

        for(char ch : str.toCharArray()) {
            if(Character.isLetter(ch))
                result += ch;
        }

        System.out.println(result);
    }
}