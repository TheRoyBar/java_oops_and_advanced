class A{
    void show(){
        System.out.println("AAA");
    }
}
class B extends A{
    void show(){
        System.out.println("BBB");
    }
}

class C extends B{
    void show(){
        System.out.println("CCC");
    }
}

class Test{
    public static void main(String[] args){
        A ob1 = new B();
        A ob2 = new C();
        ob1.show();
        ob2.show();
        B ob3 = new C();
        ob3.show();


    }
}
