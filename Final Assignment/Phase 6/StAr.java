class StAr {
    int arr[] = new int[5];
    int top = -1;

    void push(int x){
        if(top == arr.length-1) return;
        arr[++top] = x;
    }

    int pop(){
        if(top==-1) return -1;
        return arr[top--];
    }
}