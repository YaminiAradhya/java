class Institution6 {
    String name;
    String location;

    Institution6(String name, String location) {
        this.name = name;
        this.location = location;
        System.out.println("Institution Created");
    }

    void cleanup() {
        System.out.println("Institution Cleaned");
    }
}

class College6 extends Institution6 {
    String university;
    int departments;

    College6(String name, String location,
             String university, int departments) {
        super(name, location);
        this.university = university;
        this.departments = departments;
        System.out.println("College Created");
    }

    void cleanup() {
        System.out.println("College Cleaned");
        super.cleanup();
    }
}

class Department6 extends College6 {
    String deptName;
    String hod;

    Department6(String name, String location, String university,
                int departments, String deptName, String hod) {
        super(name, location, university, departments);
        this.deptName = deptName;
        this.hod = hod;
        System.out.println("Department Created");
    }

    void cleanup() {
        System.out.println("Department Cleaned");
        super.cleanup();
    }
}

class Main6 {
    public static void main(String[] args) {
        Department6 d = new Department6(
            "ABC College", "Chennai", "Anna University",
            8, "Cyber Security", "Dr Kumar");

        d.cleanup();
    }
}

/*
Creation order: Institution -> College -> Department.
Cleanup order: Department -> College -> Institution.
Java has no destructor, so cleanup() is called manually.
*/