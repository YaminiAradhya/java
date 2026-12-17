class Person4 {
    String name;
    int age;

    Person4(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student4 extends Person4 {
    int rollNumber;
    String department;

    Student4(String name, int age, int roll, String dept) {
        super(name, age);
        rollNumber = roll;
        department = dept;
    }

    void display() {
        super.display();
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Department: " + department);
    }
}

class GraduateStudent4 extends Student4 {
    double cgpa;
    String thesisTitle;

    GraduateStudent4(String name, int age, int roll, String dept,
                     double cgpa, String thesis) {
        super(name, age, roll, dept);
        this.cgpa = cgpa;
        thesisTitle = thesis;
    }

    String result() {
        if (cgpa >= 8.5)
            return "Distinction";
        else if (cgpa >= 7)
            return "First Class";
        else
            return "Pass";
    }

    void display() {
        super.display();
        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis: " + thesisTitle);
        System.out.println("Result: " + result());
        System.out.println("----------------");
    }
}

class Main4 {
    public static void main(String[] args) {
        GraduateStudent4 s1 = new GraduateStudent4(
            "Anu", 22, 101, "CSE", 9.1, "Cyber Security");

        GraduateStudent4 s2 = new GraduateStudent4(
            "Bala", 23, 102, "IT", 7.5, "Cloud Computing");

        GraduateStudent4 s3 = new GraduateStudent4(
            "Devi", 22, 103, "ECE", 6.5, "IoT");

        s1.display();
        s2.display();
        s3.display();
    }
}