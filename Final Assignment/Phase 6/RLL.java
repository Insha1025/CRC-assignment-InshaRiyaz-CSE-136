class RLL{
    static class Node {
        int data; Node next;
        Node(int d){ data=d; }
    }

    Node head;

    void reverse(){
        Node prev=null, curr=head, next;
        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        head=prev;
    }
}