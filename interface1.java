interface A{
    void show(); // this method is implicitly public
}

class B implements A{
    public void show(){ // The method must be declared as public, because the method within this interface is implicitly public.
        System.out.println("AAAA");
    }
}

class Test{
    public static void main(String[] args) {
        B obj = new B();
        obj.show();
    }
}
