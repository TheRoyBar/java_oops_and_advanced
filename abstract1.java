abstract class A{
    abstract void show();
}

class B extends A{
    void show(){
        System.out.println("AaAaA");
    }
}

class Test{
    public static void main(String[] args){
        B obj = new B();
        obj.show();
    }
}
