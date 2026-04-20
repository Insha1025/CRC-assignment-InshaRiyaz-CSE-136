class CallD {

    static int change(int x) { 
        x = x + 10;
        return x;
    }

    static void changeArr(int a[]) { 
        a[0] = 99;
    }

    public static void main(String[] args) {
        int x = 5;
        x = change(x);
        System.out.println("Value: " + x); 

        int arr[] = {1,2,3};
        changeArr(arr);
        System.out.println("Reference: " + arr[0]); 
    }
}