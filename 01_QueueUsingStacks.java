import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class QueueUsingStacks {
    static class MyQueue {
        Deque<Integer> input = new ArrayDeque<>();
        Deque<Integer> output = new ArrayDeque<>();

        void enqueue(int x) { input.push(x); }

        void moveElements() {
            if (output.isEmpty()) {
                while (!input.isEmpty()) output.push(input.pop());
            }
        }

        int dequeue() {
            moveElements();
            if (output.isEmpty()) throw new IllegalStateException("Queue is empty");
            return output.pop();
        }

        int peek() {
            moveElements();
            if (output.isEmpty()) throw new IllegalStateException("Queue is empty");
            return output.peek();
        }

        boolean isEmpty() { return input.isEmpty() && output.isEmpty(); }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MyQueue q = new MyQueue();
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) q.enqueue(sc.nextInt());

        if (q.isEmpty()) System.out.println("Queue is empty");
        else {
            System.out.println("Front: " + q.peek());
            System.out.print("Dequeued elements: ");
            while (!q.isEmpty()) System.out.print(q.dequeue() + " ");
            System.out.println();
        }
        sc.close();
    }
}
