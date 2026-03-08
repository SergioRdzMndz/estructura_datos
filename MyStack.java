public class MyStack {
    private Node top;

    public MyStack() {
        this.top = null;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void push(Person person) {
        Node newNode = new Node(person);
        if (isEmpty()) {
            top = newNode;
        } else {
            newNode.next = top;
            top = newNode;
        }
    }

    public Person pop() {
        if (isEmpty()) return null;
        Person person = top.data;
        top = top.next;
        return person;
    }

    public Person peek() {
        if (isEmpty()) return null;
        return top.data;
    }
}