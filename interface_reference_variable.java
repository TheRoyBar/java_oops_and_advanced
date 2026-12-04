interface A{
    void show();
}

class B implements A{
    public void show(){
        System.out.println("AAA");
    }
}

class C implements A{
    public void show(){
        System.out.println("BBB");
    }
}

class Test{
    public static void main(String [] args){
        A obj = new B();
        obj.show();
        A obj2 = new C();
        obj2.show();
    }
}
