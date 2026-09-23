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
        Student s = new Student("Shubham", 2, 98);
        s.display();
    }
}
