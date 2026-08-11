import java.util.Scanner;

public class CircularDeleteBeginning {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static Node deleteFromBeginning(Node head) {

        if (head == null) {
            System.out.println("List is empty.");
            return null;
        }

        if (head.next == head) {
            return null;
        }

        Node last = head;

        while (last.next != head) {
            last = last.next;
        }

        head = head.next;
        last.next = head;

        return head;
    }

    static Node insertAtEnd(Node head, int data) {

        Node newNode = new Node(data);

        if (head == null) {
            newNode.next = newNode;
            return newNode;
        }

        Node temp = head;

        while (temp.next != head) {
            temp = temp.next;
        }

        temp.next = newNode;
        newNode.next = head;

        return head;
    }

    static void display(Node head) {

        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        Node temp = head;

        do {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        } while (temp != head);

        System.out.println("HEAD");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Node head = null;

        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter data: ");
            int data = sc.nextInt();
            head = insertAtEnd(head, data);
        }

        System.out.println("Original Circular Linked List:");
        display(head);

        head = deleteFromBeginning(head);

        System.out.println("After deleting first node:");
        display(head);

        sc.close();
    }
}
