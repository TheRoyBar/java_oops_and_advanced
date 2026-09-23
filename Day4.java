class A{
    private int val = 100;
    // void Show(){
    //     B obj = new B();
    //     obj.display();
    // }
    class B {
        void display(){
            System.out.println(val);
        }
    }
}

class Test{
    public static void main(String[] args) {
        A obj1 = new A();
        obj1.new B().display();
    }
}
