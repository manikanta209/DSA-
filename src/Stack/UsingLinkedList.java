package Stack;

class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedListStack {
    private Node top;
    private int size;

    // Constructor
    public LinkedListStack() {
        this.top = null;
        this.size = 0;
    }

    // Push operation - Add element to top of stack
    public void push(int value) {
        Node newNode = new Node(value);

        // If stack is empty, new node becomes top
        if (isEmpty()) {
            top = newNode;
        } else {
            // New node points to current top, then becomes new top
            newNode.next = top;
            top = newNode;
        }
        size++;
        System.out.println("Pushed " + value + " to stack");
    }

    // Pop operation - Remove and return top element
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow! Cannot pop from empty stack");
            return -1;
        }

        int value = top.data;
        top = top.next;  // Move top to next node
        size--;
        System.out.println("Popped " + value + " from stack");
        return value;
    }

    // Peek operation - Return top element without removing
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty! Cannot peek");
            return -1;
        }
        return top.data;
    }

    // Delete entire stack
    public void deleteStack() {
        top = null;
        size = 0;
        System.out.println("Stack deleted successfully");
    }

    // Delete at position - Delete element at specific position
    public void deleteAtPosition(int position) {
        if (isEmpty()) {
            System.out.println("Stack is empty! Cannot delete");
            return;
        }

        if (position < 0 || position >= size) {
            System.out.println("Invalid position! Position should be between 0 and " + (size - 1));
            return;
        }

        // If deleting top element
        if (position == 0) {
            pop();
            return;
        }

        // Traverse to node before the one to delete
        Node current = top;
        for (int i = 0; i < position - 1; i++) {
            current = current.next;
        }

        // Delete the node
        Node nodeToDelete = current.next;
        current.next = nodeToDelete.next;
        nodeToDelete.next = null;  // Help garbage collection
        size--;

        System.out.println("Deleted element at position " + position);
    }

    // Check if stack is empty
    public boolean isEmpty() {
        return top == null;
    }

    // Get stack size
    public int size() {
        return size;
    }

    // Display stack elements
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }

        System.out.print("Stack elements (top to bottom): ");
        Node current = top;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }

    // Search for an element
    public boolean search(int value) {
        Node current = top;
        int position = 0;

        while (current != null) {
            if (current.data == value) {
                System.out.println("Element " + value + " found at position " + position);
                return true;
            }
            current = current.next;
            position++;
        }

        System.out.println("Element " + value + " not found in stack");
        return false;
    }

    // Get element at position
    public int get(int position) {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }

        if (position < 0 || position >= size) {
            System.out.println("Invalid position");
            return -1;
        }

        Node current = top;
        for (int i = 0; i < position; i++) {
            current = current.next;
        }

        return current.data;
    }
}