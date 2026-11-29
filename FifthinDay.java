abstract class Person{
    String Name;
    int Age;
    Person(String n, int a){
        this.Name = n;
        this.Age = a;
        System.out.println("Costructor Person was called.");
    }
    abstract void Info();
}

class Employee extends Person{
    int id;
    int salary;
    Employee(String n, int a, int id, int s){
        super(n,a);
        this.id = id;
        this.salary = s;
        System.out.println("Constructor Employee was called.");
    }

    void Info(){
        System.out.println(Name+" "+Age+" "+id+" "+"s");
    }
}

class Student extends Person{
    int roll;
    String stream;
    Student(String n, int a, int r, String x){
        super(n,a);
        this.roll = r;
        this.stream = x;
        System.out.println("Constructor Student was called.");
    }

    void Info(){
        System.out.println(Name+" "+Age+" "+roll+" "+"x");
    }
}

class Test{
    public static void main(String[] args){
        Employee e1 = new Employee("Shubham", 02, 001, 5000000);
        e1.Info();
        Student s1 = new Student("Roy", 23, 02, "Computer");
        s1.Info();
    }
}
