package lk.dilans.app.dsaassignment.task4_studentsearch;

public class StudentSearch {
    private final StudentIdHashTable idIndex;
    private final StudentNameTrie nameIndex;

    public StudentSearch() {
        idIndex = new StudentIdHashTable(53);
        nameIndex = new StudentNameTrie();
    }

    public void addStudent(int id, String name) {
        Student student = new Student(id, name);
        idIndex.put(id, student);        // O(1) average by ID
        nameIndex.trieInsert(student);   // O(L) by name
    }

    public String findById(int id) {
        Student student = idIndex.get(id);
        if (student == null) {
            return "Student not found";
        } else {
            return student.toString();
        }
    }

    public void findByNamePrefix(String prefix) {
        nameIndex.trieSearchPrefixAndPrint(prefix);
    }

    public boolean removeById(int id) {
        Student student = idIndex.remove(id);
        if (student == null) {
            return false;
        }

        nameIndex.removeByName(student.name);
        return true;
    }

    public void printAllStudents() {
        idIndex.printAll();
    }
}
