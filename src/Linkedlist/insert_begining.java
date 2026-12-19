
package Linkedlist;

import java.util.Scanner;

public class insert_begining {

    static class node {
        int data;
        node next;

        node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static void main(String[] args) {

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

        // Insert node at beginning
        int value = sc.nextInt();

        node newnode = new node(value);

        newnode.next = head;
        head = newnode;

        // Display linked list
        node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        sc.close();
    }
}
