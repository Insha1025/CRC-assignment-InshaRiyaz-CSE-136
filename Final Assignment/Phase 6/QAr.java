class QAr {
    int arr[] = new int[5];
    int front=0, rear=-1;

    void enqueue(int x){
        if(rear == arr.length-1) return;
        arr[++rear] = x;
    }

    int dequeue(){
        if(front>rear) return -1;
        return arr[front++];
    }
}