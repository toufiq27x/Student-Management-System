import java.util.*;

public class StudentManagementSystem {
    public static void main(String[] args) {

        List<Student> studentList = new ArrayList<>();


        Student s1 = new Student(101, "Alice", "CSE");
        Student s2 = new Student(102, "Bob", "EEE");
        Student s3 = new Student(103, "Charlie", "BBA");
        Student s4 = new Student(104, "David", "LAW");
        Student s5 = new Student(105, "Eve", "CSE");


        studentList.add(s1);
        studentList.add(s2);
        studentList.add(s3);
        studentList.add(s4);
        studentList.add(s5);


        System.out.println("All Students:");
        for (Student s : studentList) {
            System.out.println(s);
        }


        Student newStudent = new Student(106, "Frank", "ARCH");
        studentList.add(2, newStudent); // insert at index 2


        studentList.remove(4);


        Set<Student> courseEnrollment = new HashSet<>();


        courseEnrollment.add(s1);
        courseEnrollment.add(s2);
        courseEnrollment.add(s3);


        System.out.println("\nTrying to add a duplicate:");
        boolean added = courseEnrollment.add(new Student(101, "Alice", "CSE"));
        System.out.println("Was duplicate added? " + added); // false


        System.out.println("\nCheck if student ID 102 is enrolled:");
        System.out.println(courseEnrollment.contains(s2)); // true


        System.out.println("\nEnrolled Students (HashSet):");
        for (Student s : courseEnrollment) {
            System.out.println(s);
        }


        Map<Integer, Student> studentMap = new HashMap<>();

        for (Student s : studentList) {
            studentMap.put(s.getStudentId(), s);
        }

        
        int lookupId = 103;
        Student found = studentMap.get(lookupId);

        System.out.println("\nLookup Student with ID " + lookupId + ":");
        if (found != null) {
            System.out.println(found);
        } else {
            System.out.println("Student not found.");
        }
    }
}