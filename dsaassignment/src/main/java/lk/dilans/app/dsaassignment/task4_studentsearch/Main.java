package lk.dilans.app.dsaassignment.task4_studentsearch;

public class Main {
    public static void main(String[] args) {

        StudentSearch studentSearch = new StudentSearch();

        studentSearch.addStudent(2023001, "Anuki Perera");
        studentSearch.addStudent(2023002, "Kasun Silva");
        studentSearch.addStudent(2023003, "Nimal Jayasena");
        studentSearch.addStudent(2023004, "Dinesh Fernando");
        studentSearch.addStudent(2023005, "Pavithra Samarasinghe");

        System.out.println("Search student by Id:");
        System.out.println(studentSearch.findById(2023003));
        System.out.println();

        System.out.println("Search student by prefix 'Anu' " +
                "(expected result is 'Anuki Perera'):");
        studentSearch.findByNamePrefix("Anu");
        System.out.println();

        System.out.println("Add new student records:");
        studentSearch.addStudent(2023006, "Test Student");
        studentSearch.printAllStudents();
        System.out.println();

        System.out.println("Remove student by Id (removing 2023004):");
        studentSearch.removeById(2023004);

        System.out.println("All students after removal:");
        studentSearch.printAllStudents();
        System.out.println();

        //no prefix search results for removed student - consistency
        System.out.println("Search prefix 'Din' after removal:");
        studentSearch.findByNamePrefix("Din");

    }
}
