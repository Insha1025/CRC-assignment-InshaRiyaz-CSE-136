class SLL {
    static class Node {
        int data; Node next;
        Node(int d){ data=d; }
    }

    Node top;

    void push(int x){
        Node n = new Node(x);
        n.next = top;
        top = n;
    }

    int pop(){
        if(top==null) return -1;
        int val = top.data;
        top = top.next;
        return val;
    }
}