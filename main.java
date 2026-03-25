class main {
    public static void main(String[] args) {
        linkedList linkedList1 = new linkedList();
        linkedList1.add(21);
        linkedList1.add(43);
        linkedList1.add(23);
        linkedList1.add(1);
        linkedList1.add(5);
        linkedList1.add(120);
        linkedList1.display();
        linkedList1.find(1);
        linkedList1.find(22);
        linkedList1.delete(21);
        linkedList1.delete(25);
        linkedList1.display();
    }
}

class linkedList {
    Node head;
    Node tail;

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public void add(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    public void display() {
        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public Node find(int value) {
        Node current = head;
        while (current != null) {
            if (current.data == value) {
                System.out.println("Элемент " + value + " найден)");
                return current;
            }
            current = current.next;
        }
        System.out.println("Элемент " + value + " не найден(((");
        return null;
    }

    public void delete(int value) {
        if (head == null) return;

        // 1. Удалили голову
        if (head.data == value) {
            head = head.next;
            if (head == null) tail = null;
            System.out.println("Элемент " + value + " удален!");
            return;
        }

        Node prev = head;
        Node current = head.next;

        // 2. Ищем и удаляем в середине или хвосте
        while (current != null) {
            if (current.data == value) {
                prev.next = current.next;
                if (current == tail) {
                    tail = prev;
                }
                System.out.println("Элемент " + value + " удален!"); // Печатаем прямо перед выходом!
                return;
            }
            prev = current;
            current = current.next;
        }

        // 3. Никого не нашли
        System.out.println("Элемент " + value + " для удаления не найден((");
    }
}
