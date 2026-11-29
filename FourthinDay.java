abstract class A{
    abstract void show();
    void Display(){
        System.out.println("BBB");
    }
}

class B extends A{
    void show(){
        System.out.println("AAA");
    }
}

class Test{
    public static void main(String[] args){
        B ob1 = new B();
        ob1.show();
        ob1.Display();
    }
}
