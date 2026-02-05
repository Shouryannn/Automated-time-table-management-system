import java.util.*;
class Teacher {
    String teacherName;
    Set<String> subjects;
    LinkedHashMap<DayTimeSlot, TeacherSession> teacherSchedule;
    int sessionCount=0;

    Teacher(String name) {
        this.teacherName = name;
        this.subjects = new HashSet<>();
        this.teacherSchedule = new LinkedHashMap<>();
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

    public void addTeacherSession(String day, int timeSlot, String batchName, String classroomName) {
        DayTimeSlot slot = new DayTimeSlot(day, timeSlot);
        teacherSchedule.put(slot, new TeacherSession(batchName, classroomName));
    }

    public void printSchedule() {
        System.out.println("Schedule for Teacher: " + teacherName);
        for (Map.Entry<DayTimeSlot, TeacherSession> entry : teacherSchedule.entrySet()) {
            DayTimeSlot dayTime = entry.getKey();
            TeacherSession session = entry.getValue();
            System.out.println(dayTime + " - " + session);
        }
        System.out.println();
    }

    class TeacherSession {
        String batchName;
        String classroomName;

        TeacherSession(String batchName, String classroomName) {
            this.batchName = batchName;
            this.classroomName = classroomName;
        }

        @Override
        public String toString() {
            return "Batch: " + batchName + ", Classroom: " + classroomName;
        }
    }
}