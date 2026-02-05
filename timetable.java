
public class timetable {
    public static void main(String[] args) {
        TimetableGeneration timetable = new TimetableGeneration(12);
    
        // Adding classrooms
        for (int i = 1; i <= 6; i++) {
            timetable.addClassRoom(new ClassRoom("1020" + i, 60, false));
        }
    
        // Adding students
        String[] subjects = {"PPL", "Linux", "Maths", "Learning Conversation"};
        for (int i = 1; i <= 8; i++) {
            Student student = new Student("Batch" + i, 60);
            for (String subject : subjects) {
                student.addSubjects(subject);
            }
            timetable.addStudent(student);
        }
    
        // Adding teachers
        Teacher teacher1 = new Teacher("Mr. Sandeep Chaurasiya");
        teacher1.addSubjects("PPL");
        teacher1.addSubjects("Linux");
    
        Teacher teacher2 = new Teacher("Ms. Mohini Gupta");
        teacher2.addSubjects("Maths");
        
    
        Teacher teacher3 = new Teacher("Ms. Sheetal Oberoi");
        teacher3.addSubjects("Learning Conversation");
    
        timetable.addTeacher(teacher1);
        timetable.addTeacher(teacher2);
        timetable.addTeacher(teacher3);
    
        // Generate timetable
        timetable.generateTimetable();
    
        // Print timetable
        timetable.printTimetable();
        timetable.generateAndStoreTimeTable();
    }
    
    }
