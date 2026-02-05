import java.util.*;
class ClassRoom {
    String className;
    int capacity;
    boolean isLab;
    LinkedHashMap<DayTimeSlot, ClassRoomSession> classSchedule;
    int sessionCount=0;

    ClassRoom(String name, int capacity, boolean lab) {
        this.className = name;
        this.capacity = capacity;
        this.isLab = lab;
        this.classSchedule = new LinkedHashMap<>();
    }

    public void addClassSession(String day, int timeSlot, String batchName, String teacherName) {
        DayTimeSlot slot = new DayTimeSlot(day, timeSlot);
        classSchedule.put(slot, new ClassRoomSession(batchName, teacherName));
    }
    public void incrementSessionCount() {
        sessionCount++;
    }

    public void decrementSessionCount() {
        sessionCount--;
    }

    public void printSchedule() {
        System.out.println("Schedule for Classroom: " + className);
        for (Map.Entry<DayTimeSlot, ClassRoomSession> entry : classSchedule.entrySet()) {
            DayTimeSlot dayTime = entry.getKey();
            ClassRoomSession session = entry.getValue();
            System.out.println(dayTime + " - " + session);
        }
        System.out.println();
    }

    class ClassRoomSession {
        public String batchName;
        public String teacherName;

        public ClassRoomSession(String batchName, String teacherName) {
            this.batchName = batchName;
            this.teacherName = teacherName;
        }

        @Override
        public String toString() {
            return "Batch: " + batchName + ", Teacher: " + teacherName;
        }
    }
}
