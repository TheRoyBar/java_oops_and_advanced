class A{
    A(){
        System.out.println("Constructor 1 is called.");
    }
}

class B extends A{
    B(){
        System.out.println("Constructor 2 is called.");
    }
}

class C extends B{
    C(){
        System.out.println("Constructor 3 is called.");
    }
}
class Test{
    public static void main(String[] args){
        C obj=new C();
    }
}
