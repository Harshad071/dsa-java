import java.util.*;

class Solution {

    static class Queue {
        Deque<Integer> deque = new LinkedList<>();

        public void add(int x) {
            deque.addLast(x);
        }

        public int remove() {
            return deque.removeFirst();
        }

        public int peek() {
            return deque.getFirst();
        }
    }

    static class Stack {
        Deque<Integer> deque = new LinkedList<>();

        public void push(int x) {
            deque.addLast(x);
        }

        public int pop() {
            return deque.removeLast();
        }

        public int peek() {
            return deque.getLast();
        }
    }

    public static void main(String[] args) {

        // Queue
        Queue q = new Queue();

        q.add(1);
        System.out.println("Added: 1");

        q.add(2);
        System.out.println("Added: 2");

        q.add(3);
        System.out.println("Added: 3");

        System.out.println("Removed: " + q.remove());
        System.out.println("Front: " + q.peek());

        // Stack
        Stack st = new Stack();

        st.push(10);
        System.out.println("Pushed: 10");

        st.push(20);
        System.out.println("Pushed: 20");

        st.push(30);
        System.out.println("Pushed: 30");

        System.out.println("Top: " + st.peek());
        System.out.println("Popped: " + st.pop());
        System.out.println("Top after pop: " + st.peek());
    }
}