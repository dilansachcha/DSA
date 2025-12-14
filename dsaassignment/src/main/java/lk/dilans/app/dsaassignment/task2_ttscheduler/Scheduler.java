package lk.dilans.app.dsaassignment.task2_ttscheduler;

public class Scheduler {

    private static final int DAYS = 5;
    private static final int TIMESLOTS = 4;

    private final String teacherName;

    // 2D array - rows = days , columns = timeslots
    private final String[][] timetable;

    public Scheduler(String teacherName) {
        this.teacherName = teacherName;
        this.timetable = new String[DAYS][TIMESLOTS];
    }

    private int getSlotIndex(String time) {
        if (time == null) {
            return -1;
        }

        switch(time.trim().toUpperCase()) {
            case "9AM":
                return 0;
            case "10AM":
                return 1;
            case "11AM":
                return 2;
            case "1PM":
                return 3;
            default:
                return -1;
        }
    }

    private int getDayIndex(String day) {
        if (day == null) {
            return -1;
        }

        switch(day.trim().toLowerCase()) {
            case "mon":
                return 0;
            case "tue":
                return 1;
            case "wed":
                return 2;
            case "thu":
                return 3;
            case "fri":
                return 4;
            default:
                return -1;
        }
    }

    public void addSubject(String day, String time, String subject) {
        int dayIndex = getDayIndex(day);
        int slotIndex = getSlotIndex(time);

        if (dayIndex == -1 || slotIndex == -1) {
            System.out.println("Invalid day or time");
            return;
        }

        //Prevent double booking
        if (timetable[dayIndex][slotIndex] != null) {
            System.out.println("Conflict - "
                    + teacherName
                    + " already has a class at "
                    + day + " " + time);
            return;
        }

        timetable[dayIndex][slotIndex] = subject;
    }

    public void updateSubject(String day, String time, String subject) {
        int dayIndex = getDayIndex(day);
        int slotIndex = getSlotIndex(time);

        if (dayIndex == -1 || slotIndex == -1) {
            System.out.println("Invalid day or time");
            return;
        }

        timetable[dayIndex][slotIndex] = subject;
    }

    //Reschedule slot
    public void rescheduleSubject(String oldDay, String oldTime, String newDay, String newTime) {
        int oldDayIndex = getDayIndex(oldDay);
        int oldSlotIndex = getSlotIndex(oldTime);
        int newDayIndex = getDayIndex(newDay);
        int newSlotIndex = getSlotIndex(newTime);

        if (oldDayIndex == -1 || oldSlotIndex == -1 ||
                newDayIndex == -1 || newSlotIndex == -1) {
            System.out.println("Invalid day or time");
            return;
        }

        String subject = timetable[oldDayIndex][oldSlotIndex];
        if (subject == null) {
            System.out.println("No class to move from that old slot");
            return;
        }

        if (timetable[newDayIndex][newSlotIndex] != null) {
            System.out.println("Cannot reschedule; new time slot already occupied");
            return;
        }

        timetable[oldDayIndex][oldSlotIndex] = null;
        timetable[newDayIndex][newSlotIndex] = subject;
    }

    public void printTimetable() {
        System.out.println(teacherName + ": ");

        System.out.print("\tSubjects: ");
        boolean hasSubject = false;

        // Subjects - nested loop
        for (int day = 0; day < DAYS; day++) {
            for (int slot = 0; slot < TIMESLOTS; slot++) {
                if (timetable[day][slot] != null) {
                    if (hasSubject) {
                        System.out.print(", ");
                    }
                    System.out.print(timetable[day][slot]);
                    hasSubject = true;
                }
            }
        }

        if (!hasSubject) {
            System.out.print("No subjects");
        }
        System.out.println();

        System.out.print("\tAllocated Slots: ");

        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri"};
        String[] times = {"9AM", "10AM", "11AM", "1PM"};
        boolean hasSlots = false;

        // Slots - nested loop
        for (int day = 0; day < DAYS; day++) {
            for (int slot = 0; slot < TIMESLOTS; slot++) {
                if (timetable[day][slot] != null) {
                    if (hasSlots) {
                        System.out.print(", ");
                    }

                    System.out.print(days[day] + " " + times[slot]);
                    hasSlots = true;
                }
            }
        }

        if (!hasSlots) {
            System.out.print("No allocated slots");
        }

        System.out.println();
    }
}