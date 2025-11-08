class Node<T> {
    T data; 
    Node<T> next;

    public Node(T data) {
        this.data = data;
        this.next = null;
    }
}

class IntegerStack<T> {
    private Node<T> head;
    private int size;

    public IntegerStack() {
        this.head = null;
        this.size = 0;
    }

    public void push(T data) {
        Node<T> oldhead = head;
        head = new Node<>(data);
        head.next = oldhead;
        size++;
    }

    public T pop() {
        T data = head.data;
        head = head.next;
        size--;
        return data;
    }


    public T peek() {
        return head.data;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int size() {
        return size;
    }
}

public class AssignmentOne {

    public static int longestValidParentheses(String s) {
        IntegerStack <Integer> stack = new IntegerStack<>();
        stack.push(-1);
        int maxLen = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {
                stack.pop();
                if (stack.isEmpty()) {
                    stack.push(i);
                }else{
                    int len = i - stack.peek();
                    if (len > maxLen) {
                        maxLen = len;
                    }
                }
            }
        }
        return maxLen;
    }
}

