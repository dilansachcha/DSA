package lk.dilans.app.dsaassignment.task1_groceryinventory;

public class Main {
    public static void main(String[] args) {

        Inventory branchA = new Inventory(20, "Branch A");
        Inventory branchB = new Inventory(20, "Branch B");
        Inventory branchC = new Inventory(20, "Branch C");

        branchA.addProduct("Rice", 120);
        branchA.addProduct("Milk", 90);
        branchA.addProduct("Apples", 60);

        branchB.addProduct("Milk", 130);
        branchB.addProduct("Carrots", 75);
        branchB.addProduct("Rice", 100);

        branchC.addProduct("Apples", 50);
        branchC.addProduct("Carrots", 100);
        branchC.addProduct("Bread", 80);

        System.out.println("Branch A Inventory:");
        branchA.print();

        System.out.println("Branch B Inventory:");
        branchB.print();

        System.out.println("Branch C Inventory:");
        branchC.print();

        System.out.println("Update branch A:");
        branchA.updateProduct("Rice", 40);
        branchA.print();

        System.out.println("Remove item from branch C:");
        branchC.removeProduct("Bread");
        branchC.print();

        Inventory.getReport();
    }
}
