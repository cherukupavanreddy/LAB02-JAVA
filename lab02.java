class Student {
    String name;
    int id;
    String branch;

    Student(String n, int i, String b) {
        name = n;
        id = i;
        branch = b;
    }

    void display() {
        System.out.println("Student name: " + name);
        System.out.println("Student id: " + id);
        System.out.println("Student branch: " + branch);
        System.out.println("----------------------");
    }

    public static void main(String[] args) {
        Student s1 = new Student("pavan", 57, "DS");
        Student s2 = new Student("vinay", 21, "CSE");
        Student s3 = new Student("Mahesh", 15, "AIML");

        s1.display();
        s2.display();
        s3.display();
    }
}
