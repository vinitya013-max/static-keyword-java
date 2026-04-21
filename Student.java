class Student {
    static String college = "ABC College"; 
    String name;

    Student(String n) {
        name = n;
    }

    void display() {
        System.out.println(name + " - " + college);
    }
    public static void main(String[] args) {
        Student s1 = new Student("Vinit");
        Student s2 = new Student("Rahul");

        s1.display();
        s2.display();
    }
}