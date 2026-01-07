class Student {
    public String name;
    private int marks;
    protected String grade;
    int rollNumber;
    public void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
            calculateGrade();  
        } else {
            System.out.println("Invalid marks");
        }
    }


    private void calculateGrade() {
        if (marks >= 80) {
            grade = "A";
        } else if (marks >= 60) {
            grade = "B";
        } else if (marks >= 40) {
            grade = "C";
        } else {
            grade = "Fail";
        }
    }

  
    public String getGrade() {
        return grade;
    }

    
    protected void displayBasicInfo() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
    }
}


class Teacher extends Student {

    void showStudentInfo() {
        displayBasicInfo();      
        System.out.println("Grade: " + grade); 
    }
}

public class SchoolMain {
    public static void main(String[] args) {

        Student s = new Student();

        s.name = "Rahul";     
        s.rollNumber = 101;      
        s.setMarks(85);          

        System.out.println("Grade: " + s.getGrade());

        Teacher t = new Teacher();
        t.name = "Amit";
        t.rollNumber = 102;
        t.setMarks(72);

        t.showStudentInfo();
    }
}
