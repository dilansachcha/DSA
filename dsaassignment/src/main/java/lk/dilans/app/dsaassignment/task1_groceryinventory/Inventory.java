package lk.dilans.app.dsaassignment.task1_groceryinventory;

public class Inventory {

    private final int size;
    private final Node[] bucket;

    // for report
    private static final Inventory[] allBranches = new Inventory[10];
    private static int branchCount = 0;

    private final String branchName;

    public Inventory(int size, String branchName) {
        this.size = size;
        this.bucket = new Node[size];
        this.branchName = branchName;

        if (branchCount < allBranches.length) {
            allBranches[branchCount++] = this;
        }
    }

    // Hash function
    private int getIndex(String key) {
        return Math.abs(key.hashCode()) % size;
    }

    public void addProduct(String key, int quantity) {
        int index = getIndex(key);
        Node head = bucket[index];

        while (head != null) {
            if (head.key.equals(key)) {
                System.out.println("Product already exists");
                return;
            }
            head = head.next;
        }

        Node newNode = new Node(key, quantity);
        newNode.next = bucket[index];
        bucket[index] = newNode;
    }

    public void updateProduct(String key, int newQuantity) {
        int index = getIndex(key);
        Node head = bucket[index];

        while (head != null) {
            if (head.key.equals(key)) {
                head.value = newQuantity;
                return;
            }
            head = head.next;
        }
        System.out.println("Product not found");
    }

    public void removeProduct(String key) {
        int index = getIndex(key);
        Node head = bucket[index];
        Node previous = null;

        while (head != null) {
            if (head.key.equals(key)) {
                if (previous == null) {
                    bucket[index] = head.next;
                } else {
                    previous.next = head.next;
                }
                return;
            }
            previous = head;
            head = head.next;
        }
        System.out.println(key + " does not exist in inventory");
    }

    public int getQuantity(String key) {
        int index = getIndex(key);
        Node head = bucket[index];

        while (head != null) {
            if (head.key.equals(key)) {
                return head.value;
            }
            head = head.next;
        }
        return 0;
    }

    public void print() {
        for (int i = 0; i < size; i++) {
            Node head = bucket[i];
            while (head != null) {
                System.out.println(head.key + ": " + head.value + " units");
                head = head.next;
            }
        }
        System.out.println();
    }

    public static void getReport() {
        System.out.println("Centralized inventory report:");

        for (int b = 0; b < branchCount; b++) {
            Inventory inv = allBranches[b];
            System.out.println(inv.branchName + ":");

            int totalProducts = 0;
            int totalUnits = 0;

            for (int i = 0; i < inv.size; i++) {
                Node head = inv.bucket[i];
                while (head != null) {
                    totalProducts++;
                    totalUnits += head.value;
                    head = head.next;
                }
            }

            System.out.println("Total Products: " + totalProducts);
            System.out.println("Total Units: " + totalUnits + "\n");
        }
    }

    // Node for collisions
    private static class Node {
        String key;
        int value;
        Node next;

        Node(String key, int value) {
            this.key = key;
            this.value = value;
        }
    }
}
