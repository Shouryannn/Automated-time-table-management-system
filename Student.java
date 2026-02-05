import java.util.*;
class Student {
    public String batchName;
    public int capacity;
    Set<String> subjects;
    LinkedHashMap<DayTimeSlot, StudentSession> schedule;
    int sessionCount=0;

    public Student(String batchName, int capacity) {
        this.batchName = batchName;
        this.capacity = capacity;
        this.subjects = new HashSet<>();
        this.schedule = new LinkedHashMap<>();
    }

    public void addSubjects(String subject) {
        subjects.add(subject);
    }

    public Set<String> getSubjects() {
        return subjects;
    }
    public void incrementSessionCount() {
        sessionCount++;
    }

    public void decrementSessionCount() {
        sessionCount--;
    }

    public void addStudentSession(String day, int timeSlot, String className, String teacherName) {
        DayTimeSlot slot = new DayTimeSlot(day, timeSlot);
        schedule.put(slot, new StudentSession(className, teacherName));
    }
    public void printSchedule() {
        System.out.println("Schedule for Student Batch: " + batchName);
        for (Map.Entry<DayTimeSlot, StudentSession> entry : schedule.entrySet()) {
            DayTimeSlot dayTime = entry.getKey();
            StudentSession session = entry.getValue();
            System.out.println(dayTime + " - " + session);
        }
        System.out.println();
    }

    class StudentSession {
        public String classroomName;
        public String teacherName;

        public StudentSession(String classroomName, String teacherName) {
            this.classroomName = classroomName;
            this.teacherName = teacherName;
        }

        @Override
        public String toString() {
            return "Classroom: " + classroomName + ", Teacher: " + teacherName;
        }
    }
}
