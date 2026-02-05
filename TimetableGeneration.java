import java.util.*;
class TimetableGeneration {

    public Map<String, ClassRoom> classrooms;  // Map of classroom name to ClassRoom object
    public Map<String, Student> students;      // Map of batch name to Student object
    public Map<String, Teacher> teachers;      // Map of teacher name to Teacher object
    public int maxClassesPerBatch;             // Maximum number of classes a batch can take

    public TimetableGeneration(int maxClassesPerBatch) {
        this.classrooms = new HashMap<>();
        this.students = new HashMap<>();
        this.teachers = new HashMap<>();
        this.maxClassesPerBatch = maxClassesPerBatch;
    }

    // Add Classroom to the system
    public void addClassRoom(ClassRoom classRoom) {
        classrooms.put(classRoom.className, classRoom);
    }

    // Add Student batch to the system
    public void addStudent(Student student) {
        students.put(student.batchName, student);
    }

    // Add Teacher to the system
    public void addTeacher(Teacher teacher) {
        teachers.put(teacher.teacherName, teacher);
    }

    public void generateTimetable() {
        // Iterate over all students and assign their classes
        for (Student student : students.values()) {
            if (student.sessionCount >= maxClassesPerBatch) {
                System.out.println("Max class limit reached for batch: " + student.batchName);
                continue;
            }
    
            for (String subject : student.getSubjects()) {
                boolean allocated = false;
    
                // Find available classrooms
                List<ClassRoom> availableClassrooms = new ArrayList<>();
                for (ClassRoom classRoom : classrooms.values()) {
                    if (classRoom.sessionCount < classRoom.capacity) {
                        availableClassrooms.add(classRoom);
                    }
                }
    
                // Randomize classroom order to avoid always using the first available
                Collections.shuffle(availableClassrooms);
    
                // Iterate over each classroom and try to allocate the subject
                for (ClassRoom classRoom : availableClassrooms) {
                    for (Teacher teacher : teachers.values()) {
                        if (teacher.getSubjects().contains(subject)) {
                            // Find available time slot
                            DayTimeSlot dayTimeSlot = getAvailableTimeSlot(classRoom, teacher);
                            if (dayTimeSlot != null) {
                                student.addStudentSession(dayTimeSlot.getDay(), dayTimeSlot.getTimeSlot(),
                                        classRoom.className, teacher.teacherName);
                                classRoom.addClassSession(dayTimeSlot.getDay(), dayTimeSlot.getTimeSlot(),
                                        student.batchName, teacher.teacherName);
                                teacher.addTeacherSession(dayTimeSlot.getDay(), dayTimeSlot.getTimeSlot(),
                                        student.batchName, classRoom.className);
    
                                student.incrementSessionCount();
                                classRoom.incrementSessionCount();
                                teacher.incrementSessionCount();
                                allocated = true;
                                break;
                            }
                        }
                    }
                    if (allocated) break;
                }
    
                if (!allocated) {
                    System.out.println("Unable to allocate class for subject: " + subject + " for batch: " + student.batchName);
                }
            }
        }
    }
    

    // Find an available time slot for a class, ensuring no conflict
    public DayTimeSlot getAvailableTimeSlot(ClassRoom classRoom, Teacher teacher) {
        for (int timeSlot = 9; timeSlot <= 17; timeSlot++) { // Assuming 6 time slots per day
            for (String day : Arrays.asList("Monday", "Tuesday", "Wednesday", "Thursday", "Friday")) {
                DayTimeSlot slot = new DayTimeSlot(day, timeSlot);
                // Check if classroom, teacher, and batch are free at this time
                if (!classRoom.classSchedule.containsKey(slot) && !teacher.teacherSchedule.containsKey(slot)) {
                    return slot;  // Return the first available slot
                }
            }
        }
        return null;  // No available slot found
    }

    // Print the generated timetable for students, teachers, and classrooms
    public void printTimetable() {
        for (Student student : students.values()) {
            student.printSchedule();
        }

        for (ClassRoom classRoom : classrooms.values()) {
            classRoom.printSchedule();
        }

        for (Teacher teacher : teachers.values()) {
            teacher.printSchedule();
        }
    }

    public void generateAndStoreTimeTable() {
        // Generate timetable as before
        // generateTimetable();
        // printTimetable();

        // Store in database
        TimetableDatabaseHandler dbHandler = new TimetableDatabaseHandler();
        
        dbHandler.insertTeachers(new ArrayList<>(teachers.values()));
        dbHandler.insertStudents(new ArrayList<>(students.values()));
        dbHandler.insertClassrooms(new ArrayList<>(classrooms.values()));
        
        dbHandler.insertTeacherSchedules(new ArrayList<>(teachers.values()));
        dbHandler.insertClassroomSchedules(new ArrayList<>(classrooms.values()));
        dbHandler.insertStudentSchedules(new ArrayList<>(students.values()));
        // Call other insert methods for student and classroom schedules

        dbHandler.close();
    }
}
