
package Linkedlist;

import java.util.Scanner;

public class delete_end {

    static class node {
        int data;
        node next;

        node(int data) {
            this.data = data;
            this.next = null;
        }
    public static void main(String arr[]) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        node head = null;

        // Creating linked list
        for (int i = 0; i < n; i++) {

            int value = sc.nextInt();
            node newnode = new node(value);

            if (head == null) {
                head = newnode;
            }
            else {
                node temp = head;

                while (temp.next != null) {
                    temp = temp.next;
                }

                temp.next = newnode;
            }
        }

        // Deleting last node
        if (head == null) {
            System.out.println("List is empty");
        }
        else if (head.next == null) {
            head = null;
        }
        else {
            node temp = head;
            node prev = null;

            while (temp.next != null) {
                prev = temp;
                temp = temp.next;
            }

            prev.next = null;
        }

        // Printing linked list
        node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        sc.close();
    }
}
}
