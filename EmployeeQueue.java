package finalDs;

public class EmployeeQueue {
    private Node head;
    private Node tail;

    // Add new employee (from Head)
    public void enqueue(Employee emp) {
        Node newNode = new Node(emp);
        if (head == null) {
            head = tail = newNode;
        } else {
            // New worker goes to the start
           tail.next = newNode;
            tail = newNode;
        }
        System.out.println("Good. Employee added.");
    }

    // Remove employee (from Tail) - This is the "Dequeue" 
    public void dequeue() {
        if (tail == null) {
            System.out.println("Empty! No one to delete.");
            return;
        }

        if (head == tail) {
            System.out.println("Delete one worker: " + tail.data.name);
            head = tail = null;
            return;
        }

        // We need to find the node before the tail
        Node temp = head;
        while (temp.next != tail) {
            temp = temp.next;
        }

        System.out.println("Delete worker from tail: " + tail.data.name);
        temp.next = null;
        tail = temp; 
    }
}