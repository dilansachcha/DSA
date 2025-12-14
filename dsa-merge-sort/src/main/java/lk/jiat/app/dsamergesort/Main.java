package lk.jiat.app.dsamergesort;

public class Main {
    public static void main(String[] args){
        int[] numbers = {38, 27, 43, 3, 9, 82, 10};
        MergeSort mergeSort = new MergeSort();

        System.out.println("Before sorting: ");
        mergeSort.printArray(numbers);

        mergeSort.mergeSort(numbers, 0, numbers.length - 1);

        System.out.println("\nAfter sorting: ");
        mergeSort.printArray(numbers);
    }
}
