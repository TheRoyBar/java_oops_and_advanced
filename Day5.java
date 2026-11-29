class Student{
    private String name;
    private int roll;
    public Student(String s, int r){
        this.name = s;
        this.roll =r;
        System.out.println("Construtor is called.");
    }
    void show(){
        System.out.println("Name: "+this.name+" and Roll: "+this.roll);
    }
}

class A{
    public static void main(String[] args){
        Student arr[] = new Student[2]; // Declaration of array of 2 student variable reference.
        arr[0] = new Student("Ayan",6);
        arr[1] = new Student("Saikat", 27);

        arr[0].show();
        arr[1].show();
    }
}
