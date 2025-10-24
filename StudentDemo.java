class Student {
    String name;
    int rollNo;
    double marks;

    void setData(String n, int r, double m) {
        name = n;
        rollNo = r;
        marks = m;
    }

    void display() {
        System.out.println("Name: " + name + ", Roll No: " + rollNo + ", Marks: " + marks);
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setData("Trupti", 1, 89.5);
        s1.display();
    }
}
