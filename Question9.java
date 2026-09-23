class Student{
    String name;
    int roll;
    int marks;
    Student(String name, int roll, int marks){
        this.name = name;
        this.roll = roll;
        this.marks = marks;
    }
    void display(){
        System.out.println("Name: "+this.name);
        System.out.println("Roll: "+this.roll);
        System.out.println("Marks: "+this.marks);
    }
}

class Tes{
    public static void main(String[] args) {
        Student s1 = new Student("S", 2, 8);
        Student s2 = new Student("F", 2, 9);
        Student s3 = new Student("A", 22, 89);
        s1.display();
        s2.display();
        s3.display();
    }
}
