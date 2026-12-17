abstract class Staff8 {
    int id;
    String name;
    double salary;

    Staff8(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    abstract double calculatePay();

    void display() {
        System.out.println(name + " Salary: " + calculatePay());
    }
}

class Doctor8 extends Staff8 {
    String specialization;
    double fee;
    int patients;

    Doctor8(int id, String name, double salary,
            String specialization, double fee, int patients) {
        super(id, name, salary);
        this.specialization = specialization;
        this.fee = fee;
        this.patients = patients;
    }

    double calculatePay() {
        return salary + fee * patients;
    }
}

class Nurse8 extends Staff8 {
    String shift;
    int wardNumber;

    Nurse8(int id, String name, double salary,
           String shift, int ward) {
        super(id, name, salary);
        this.shift = shift;
        wardNumber = ward;
    }

    double calculatePay() {
        if (shift.equalsIgnoreCase("Night"))
            return salary + 2000;

        return salary;
    }
}

class Technician8 extends Staff8 {
    String labName;
    int certifications;

    Technician8(int id, String name, double salary,
                String lab, int certifications) {
        super(id, name, salary);
        labName = lab;
        this.certifications = certifications;
    }

    double calculatePay() {
        return salary + certifications * 1000;
    }
}

class Main8 {
    public static void main(String[] args) {
        Staff8[] staff = {
            new Doctor8(1, "Arun", 40000, "Cardiology", 500, 20),
            new Nurse8(2, "Meena", 25000, "Night", 5),
            new Technician8(3, "Ravi", 30000, "Testing Lab", 2)
        };

        System.out.println("Hospital Payroll");

        for (Staff8 s : staff) {
            s.display();
        }
    }
}