package com.lesson.lab;

// StackLinkedList class to implement stack operations
public class StackLinkedList {
    // Node class to represent each element in the stack
    class Node {
        String data; // Data stored in the node (e.g., an action or text)
        Node next;   // Reference to the next node

        public Node(String data) {
            this.data = data;
            this.next = null; // Initialize the next node as null
        }
    }

    private Node top; // Top of the stack

    // Constructor to initialize the stack
    public StackLinkedList() {

        // TODO 1: set the top variable to null in the constructor to indicate an empty stack

        this.top = null;

    }

    // Push Operation - Add elements to the stack
    public void push(String action) {
        // TODO 2: create a new Node object with the action

        Node newNode = new Node(action);
        // TODO 3: set the next of new node to current top

        newNode.next = this.top;

        // TODO 4: update the top to new node

        this.top = newNode;
        // TODO 5: print a confirmation message

        System.out.println("Action pushed: " + action);
    }

    //Pop Operation - Remove and return the top element of the stack
    public String pop() {
        // TODO 6: check if the stack is empty
        // TODO 7: print message if the stack is empty and return null

        if (this.top == null) {
            System.out.println("Stack empty");
            return null;
        }

        // TODO 8: store the data of the top node

        String action = this.top.data;

        // TODO 9: update the top pointer to the next node

        this.top = this.top.next;

        // TODO 10: print a confirmation message and return the removed data

        System.out.println("Action popped: " + action);

        return "";
    }

    // Peek Operation - Display the top element without removing it
    public String peek() {
        // TODO 11: check if the stack is empty
        // TODO 12: print message if the stack is empty and return null
        if (this.top == null) {
            System.out.println("Stack empty");
            return null;

        }

        // TODO 13: retrieve the data from the top node

        String action = this.top.data;
        System.out.println("Action peeked: " + action);

        // TODO 14: print the top element data
        // TODO 15: return the data from the top node
        return this.top.data;
    }

    // Display All Elements - List all elements in the stack
    public void display() {
        // TODO 16: check if the stack is empty by verifying if top is null.
        // TODO 17: if the stack is empty, print a message and return.
        if (this.top == null) {
            System.out.println("Stack empty");
            return;
        }

        // TODO 18: initialize the current node to top.

       Node current = this.top;
        System.out.println("Stack contents: ");
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }

        // TODO 19: traverse the stack using a while loop.
        // TODO 20: print the data of the current node during each iteration.
        // TODO 21: update current to current.next to move to the next node.
    }
}
