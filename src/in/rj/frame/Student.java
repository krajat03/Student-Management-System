package in.rj.frame;

public class Student {
    private String stdId, name, contact;
    private int age;
    private double grade;
    

	public Student(String stdId, String name, int age, double grade, String contact) {
        this.stdId = stdId;
        this.name = name;
        setAge(age);
        setGrade(grade);
        this.contact = contact;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return stdId;
    }

    public void setId(String stdId) {
        this.stdId = stdId;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        if (grade >= 0 && grade <= 100) {
            this.grade = grade;
        } else {
            System.out.println("Grade must be in range of (0-100)");
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Age must be positive");
        }
    }

    public void display() {
    	System.out.printf("%-15s %-20s %-8s %-8s %-15s\n",
                "Student ID", "Name", "Age", "Grade", "Contact");
        System.out.println("-".repeat(70));

        System.out.printf("%-15s %-20s %-8d %-8.2f %-15s\n",
                stdId, name,
                age, grade, contact);
        System.out.println("-".repeat(70));

    }
}
