class Parentheses {
    public static void main(String[] args) {
        String str = "(()())";
        int count = 0;

        for(char c : str.toCharArray()){
            if(c=='(') count++;
            else count--;

            if(count<0){
                System.out.println("Not Balanced");
                return;
            }
        }

        System.out.println(count==0 ? "Balanced" : "Not Balanced");
    }
}