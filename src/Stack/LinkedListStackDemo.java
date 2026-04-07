package Stack;

import java.util.Scanner;

public class LinkedListStackDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LinkedListStack stack = new LinkedListStack();

        int choice, value, position;

        do {
            System.out.println("\n--- Linked List Stack Operations ---");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Peek");
            System.out.println("4. Delete Stack (Clear all)");
            System.out.println("5. Delete at Position");
            System.out.println("6. Display Stack");
            System.out.println("7. Check if Empty");
            System.out.println("8. Get Stack Size");
            System.out.println("9. Search Element");
            System.out.println("10. Get Element at Position");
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
                    System.out.println(stack.isEmpty() ? "Stack is empty" : "Stack is not empty");
                    break;

                case 8:
                    System.out.println("Stack size: " + stack.size());
                    break;

                case 9:
                    System.out.print("Enter value to search: ");
                    value = scanner.nextInt();
                    stack.search(value);
                    break;

                case 10:
                    System.out.print("Enter position: ");
                    position = scanner.nextInt();
                    value = stack.get(position);
                    if (value != -1) {
                        System.out.println("Element at position " + position + ": " + value);
                    }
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