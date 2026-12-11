class Node {
    int data;
    Node next;
    
    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class Main {
    static Node head; // Head of the linked list

    public static void deleteNode(int key) {
        Node temp = head, prev = null;

        if (temp != null && temp.data == key) {
            head = temp.next;
            return;
        }

        while (temp != null && temp.data != key) {
            prev = temp;
            temp = temp.next;
        }

        if (temp == null) return;

        prev.next = temp.next;
    }

    public static void printList() {
        Node tnode = head;
        while (tnode != null) {
            System.out.print(tnode.data + " -> ");
            tnode = tnode.next;
        }
        System.out.println("null");
    }

    
    public static void main(String[] args) {
    
        head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);

        System.out.print("Original List : ");
        printList();

        deleteNode(2);

        System.out.print("After Deleting : ");
        
        printList();
    }
}
