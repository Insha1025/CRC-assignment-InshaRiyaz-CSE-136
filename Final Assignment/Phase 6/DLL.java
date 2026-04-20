class DLL {
    static class Node {
        int data; Node prev, next;
        Node(int d){ data=d; }
    }

    Node head;

    void insert(int d){
        Node n = new Node(d);
        if(head!=null) head.prev = n;
        n.next = head;
        head = n;
    }
}