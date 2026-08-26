class Student {

    String studentName;
    int rollNumber;
    String branch;
    double cgpa;

    void display() {
        System.out.println("Student Name : " + studentName);
        System.out.println("Roll Number  : " + rollNumber);
        System.out.println("Branch       : " + branch);
        System.out.println("CGPA         : " + cgpa);
        System.out.println();
    }
}

public class Task1_ClassesAndObjects {

    public static void main(String[] args) {

        Student s1 = new Student();
        s1.studentName = "N. Mounika";
        s1.rollNumber = 101;
        s1.branch = "CSE";
        s1.cgpa = 9.3;

        Student s2 = new Student();
        s2.studentName = "Priya";
        s2.rollNumber = 102;
        s2.branch = "ECE";
        s2.cgpa = 8.8;

        Student s3 = new Student();
        s3.studentName = "Rahul";
        s3.rollNumber = 103;
        s3.branch = "EEE";
        s3.cgpa = 8.5;

        System.out.println("----- Student 1 -----");
        s1.display();

        System.out.println("----- Student 2 -----");
        s2.display();

        System.out.println("----- Student 3 -----");
        s3.display();
    }
}
class Student {

    String studentName;
    int rollNumber;
    String branch;
    double cgpa;

    void display() {
        System.out.println("Student Name : " + studentName);
        System.out.println("Roll Number  : " + rollNumber);
        System.out.println("Branch       : " + branch);
        System.out.println("CGPA         : " + cgpa);
        System.out.println();
    }
}

public class Task1_ClassesAndObjects {

    public static void main(String[] args) {

        Student s1 = new Student();
        s1.studentName = "N. Mounika";
        s1.rollNumber = 101;
        s1.branch = "CSE";
        s1.cgpa = 9.3;

        Student s2 = new Student();
        s2.studentName = "Priya";
        s2.rollNumber = 102;
        s2.branch = "ECE";
        s2.cgpa = 8.8;

        Student s3 = new Student();
        s3.studentName = "Rahul";
        s3.rollNumber = 103;
        s3.branch = "EEE";
        s3.cgpa = 8.5;

        System.out.println("----- Student 1 -----");
        s1.display();

        System.out.println("----- Student 2 -----");
        s2.display();

        System.out.println("----- Student 3 -----");
        s3.display();
    }
}