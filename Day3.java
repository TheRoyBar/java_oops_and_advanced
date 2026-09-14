class A{
    int ax;
    // Constructor Classes
    public A(){
        System.out.println("Constructor 1 is called.");
        this.ax=12;
    }
    public A(int n){
        System.out.println("Constructor 2 is called.");
        this.ax=n;
    }
    public A(A obj){
        System.out.println("Copy Constructor is called.");
        this.ax=obj.ax;
    }
    // Show method
    public void show(){
        System.out.println("Result: "+ax);
    }
}

class Test{
    public static void main(String [] args){
        A obj1 = new A();
        obj1.show();
        A obj2 = new A(55);
        obj2.show();

        // Does not call any of the constructors instead directly reference to the object1.
        A obj3 = obj1;
        obj3.show();

        A obj4 = new A(obj2);
        obj4.show();
    }
}
