class A{
    protected int ax;
    public A(int x){
        this.ax = x;
        System.out.println("Constuctor-1 is called.");
    }
}

class B extends A{
    int bx;
    public B(int a){
        super(a);
        this.bx = a;
        System.out.println("Constuctor-2 is called.");
    }
}

class Test{
    public static void main(String[] args){
        B obj = new B(5);
    }
}
