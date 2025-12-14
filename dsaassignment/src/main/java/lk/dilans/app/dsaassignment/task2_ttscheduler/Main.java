package lk.dilans.app.dsaassignment.task2_ttscheduler;

public class Main {
    public static void main(String[] args) {

        Scheduler teacherA = new Scheduler("Teacher A");
        Scheduler teacherB = new Scheduler("Teacher B");
        Scheduler teacherC = new Scheduler("Teacher C");

        teacherA.addSubject("Mon", "9AM", "Math");
        teacherA.addSubject("Wed", "11AM", "Science");

        teacherB.addSubject("Tue", "10AM", "English");
        teacherB.addSubject("Thu", "1PM", "History");

        teacherC.addSubject("Mon", "1PM", "ICT");
        teacherC.addSubject("Fri", "9AM", "Science");

        teacherA.printTimetable();
        teacherB.printTimetable();
        teacherC.printTimetable();

        System.out.println();

        System.out.println("Update teacherA's timetable: ");
        teacherA.updateSubject("Wed", "11AM", "ICT");
        teacherA.printTimetable();

        System.out.println();

        System.out.println("Rescheduling Teacher C from Mon 1PM to Tue 1PM:");
        teacherC.rescheduleSubject("Mon", "1PM", "Tue", "1PM");
        teacherC.printTimetable();

        System.out.println();

        System.out.println("Prevent conflicts: ");
        teacherB.addSubject("Thu", "1PM", "Geography");

    }
}