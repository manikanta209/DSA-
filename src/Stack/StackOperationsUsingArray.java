package Stack;

import java.util.Scanner;

class Stack {
    private int[] arr;
    private int top;
    private int capacity;

    // Constructor to initialize stack
    public Stack(int size) {
        arr = new int[size];
        capacity = size;
        top = -1;
    }

    // Push operation - Add element to stack
    public void push(int value) {
        if (isFull()) {
            System.out.println("Stack Overflow! Cannot push " + value);
            return;
        }
        arr[++top] = value;
        System.out.println("Pushed " + value + " to stack");
    }

    // Pop operation - Remove and return top element
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow! Cannot pop from empty stack");
            return -1;
        }
        int value = arr[top--];
        System.out.println("Popped " + value + " from stack");
        return value;
    }

    // Peek operation - Return top element without removing
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty! Cannot peek");
            return -1;
        }
        return arr[top];
    }

    // Delete operation - Delete entire stack (reset)
    public void deleteStack() {
        top = -1;
        System.out.println("Stack deleted successfully");
    }

    // Delete at position - Delete element at specific position (custom operation)
    public void deleteAtPosition(int position) {
        if (isEmpty()) {
            System.out.println("Stack is empty! Cannot delete");
            return;
        }

        if (position < 0 || position > top) {
            System.out.println("Invalid position! Position should be between 0 and " + top);
            return;
        }

        // Shift elements to remove the element at given position
        for (int i = position; i < top; i++) {
            arr[i] = arr[i + 1];
        }
        top--;
        System.out.println("Deleted element at position " + position);
    }

    // Check if stack is empty
    public boolean isEmpty() {
        return top == -1;
    }

    // Check if stack is full
    public boolean isFull() {
        return top == capacity - 1;
    }

    // Get stack size
    public int size() {
        return top + 1;
    }

    // Display stack elements
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }

        System.out.print("Stack elements (top to bottom): ");
        for (int i = top; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // Get capacity of stack
    public int getCapacity() {
        return capacity;
    }
}

public class StackOperationsUsingArray{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Stack stack = null;

        System.out.print("Enter the size of stack: ");
        int size = scanner.nextInt();
        stack = new Stack(size);

        int choice, value, position;

        do {
            System.out.println("\n--- Stack Operations Menu ---");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Peek");
            System.out.println("4. Delete Stack (Clear all)");
            System.out.println("5. Delete at Position");
            System.out.println("6. Display Stack");
            System.out.println("7. Check if Empty");
            System.out.println("8. Check if Full");
            System.out.println("9. Get Stack Size");
            System.out.println("10. Get Stack Capacity");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch(choice) {
                case 1:
                    System.out.print("Enter value to push: ");
                    value = scanner.nextInt();
                    stack.push(value);
                    break;

                case 2:
                    value = stack.pop();
                    if (value != -1) {
                        System.out.println("Popped value: " + value);
                    }
                    break;

                case 3:
                    value = stack.peek();
                    if (value != -1) {
                        System.out.println("Top element: " + value);
                    }
                    break;

                case 4:
                    stack.deleteStack();
                    break;

                case 5:
                    System.out.print("Enter position to delete (0-based from top): ");
                    position = scanner.nextInt();
                    stack.deleteAtPosition(position);
                    break;

                case 6:
                    stack.display();
                    break;

                case 7:
                    if (stack.isEmpty()) {
                        System.out.println("Stack is empty");
                    } else {
                        System.out.println("Stack is not empty");
                    }
                    break;

                case 8:
                    if (stack.isFull()) {
                        System.out.println("Stack is full");
                    } else {
                        System.out.println("Stack is not full");
                    }
                    break;

                case 9:
                    System.out.println("Stack size: " + stack.size());
                    break;

                case 10:
                    System.out.println("Stack capacity: " + stack.getCapacity());
                    break;

                case 0:
                    System.out.println("Exiting program");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again");
            }
        } while(choice != 0);

        scanner.close();
    }
}