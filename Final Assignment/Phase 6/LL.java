class LL {
    static class Node {
        int data;
        Node next;
        Node(int d){ data=d; }
    }

    Node head;

    void insert(int d){
        Node n = new Node(d);
        n.next = head;
        head = n;
    }

    void delete(int key){
        Node temp = head, prev = null;

        while(temp != null && temp.data != key){
            prev = temp;
            temp = temp.next;
        }

        if(temp == null) return;
        if(prev == null) head = temp.next;
        else prev.next = temp.next;
    }

    void display(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        LinkedListDemo l = new LinkedListDemo();
        l.insert(10); l.insert(20); l.insert(30);
        l.display();
    }
}