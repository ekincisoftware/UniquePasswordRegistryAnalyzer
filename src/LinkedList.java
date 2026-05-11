public class LinkedList {
    private Node head;

    public boolean isEmpty() {
        return head == null;
    }

    public boolean add(PasswordEntry entry) {
        if (containsPassword(entry.getPassword())) {
            return false;
        }

        Node newNode = new Node(entry);

        if (head == null) {
            head = newNode;
            return true;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
        return true;
    }

    public PasswordEntry searchByUsername(String username) {
        Node current = head;

        while (current != null) {
            if (current.data.getUsername().equalsIgnoreCase(username)) {
                return current.data;
            }
            current = current.next;
        }

        return null;
    }

    public boolean containsPassword(String password) {
        Node current = head;

        while (current != null) {
            if (current.data.getPassword().equals(password)) {
                return true;
            }
            current = current.next;
        }

        return false;
    }

    public boolean deleteByUsername(String username) {
        if (head == null) {
            return false;
        }

        if (head.data.getUsername().equalsIgnoreCase(username)) {
            head = head.next;
            return true;
        }

        Node current = head;

        while (current.next != null) {
            if (current.next.data.getUsername().equalsIgnoreCase(username)) {
                current.next = current.next.next;
                return true;
            }
            current = current.next;
        }

        return false;
    }

    public void displayAll() {
        Node current = head;

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public int countWeakPasswords() {
        int count = 0;
        Node current = head;

        while (current != null) {
            if (current.data.getStrengthLabel().equals("Weak")) {
                count++;
            }
            current = current.next;
        }

        return count;
    }

    public int size() {
        int count = 0;
        Node current = head;

        while (current != null) {
            count++;
            current = current.next;
        }

        return count;
    }
}
