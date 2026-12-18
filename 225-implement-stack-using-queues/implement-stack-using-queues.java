class MyStack {
    Queue<Integer> s = new LinkedList<>();
    Queue<Integer> s2 = new LinkedList<>();

    public MyStack() {}

    public void push(int x) {
        s2.offer(x);
        while (!s.isEmpty()) {
            s2.offer(s.poll());
        }
        Queue<Integer> temp = s;
        s = s2;
        s2 = temp;
    }

    public int pop() {
        return s.poll();
    }

    public int top() {
        return s.peek();
    }

    public boolean empty() {
        return s.isEmpty();
    }
}