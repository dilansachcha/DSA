package lk.dilans.app.dsaassignment.task5_studentmarkssort;

public class Main {
    public static void main(String[] args) {

        MarksSort markSystem = new MarksSort();

        MarksSort.Student[] students = {
                new MarksSort.Student("Ayesha", 75),
                new MarksSort.Student("Thilina", 82),
                new MarksSort.Student("Nimasha", 68),
                new MarksSort.Student("Sahan", 90),
                new MarksSort.Student("Dilki", 78)
        };

        markSystem.mergeSort(students, 0, students.length - 1);
        markSystem.printLeaderboard(students);

        System.out.println("Update marks (By Index): ");
        // Updating marks of Ayesha using current index (3) in the sorted array
        students[3].marks = 94;
        markSystem.mergeSort(students, 0, students.length - 1);
        markSystem.printLeaderboard(students);

        System.out.println("Update marks (By Name): ");
        for (MarksSort.Student s : students) {
            if (s.name.equals("Nimasha")) {
                s.marks = 80;
                break;
            }
        }

        markSystem.mergeSort(students, 0, students.length - 1);
        markSystem.printLeaderboard(students);
    }
}
