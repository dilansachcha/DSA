package lk.dilans.app.dsaassignment.task4_studentsearch;

public class StudentIdHashTable {
    private final int capacity;
    private final IdNode[] buckets;

    public StudentIdHashTable(int capacity) {
        this.capacity = capacity;
        this.buckets = new IdNode[capacity];
    }

    // Hash function IDs
    private int indexFor(int key) {
        int h = key;
        if (h < 0) {
            h = -h;
        }
        return h % capacity;
    }

    public void put(int key, Student value) {
        int index = indexFor(key);
        IdNode head = buckets[index];

        IdNode current = head;
        while (current != null) {
            if (current.key == key) {
                current.value = value;
                return;
            }
            current = current.next;
        }

        IdNode node = new IdNode(key, value);
        node.next = head;
        buckets[index] = node;
    }

    public Student get(int key) {
        int index = indexFor(key);
        IdNode current = buckets[index];

        while (current != null) {
            if (current.key == key) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    public Student remove(int key) {
        int index = indexFor(key);
        IdNode current = buckets[index];
        IdNode previous = null;

        while (current != null) {
            if (current.key == key) {
                if (previous == null) {
                    buckets[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                return current.value;
            }
            previous = current;
            current = current.next;
        }
        return null;
    }

    public void printAll() {
        System.out.println("Student Records List:");
        for (int i = 0; i < capacity; i++) {
            IdNode current = buckets[i];
            while (current != null) {
                System.out.println(current.value);
                current = current.next;
            }
        }
    }

    // Node for one bucket
    private static class IdNode {
        int key;
        Student value;
        IdNode next;

        IdNode(int key, Student value) {
            this.key = key;
            this.value = value;
        }
    }
}
