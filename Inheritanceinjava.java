class A{
    public A(){
        System.out.println("Constructor A1 is called.");
    }
    public A(int x){
        System.out.println("Constructor A2 is called.");
    }
    public A(int x, int y){
        System.out.println("Constructor A3 is called.");
    }
}

class B extends A{
    public B(){
        super(10);
        System.out.println("Constructor B1 is called.");
    }
    public B(int x){
        System.out.println("Constructor B2 is called.");
    }
}

class Test{
    public static void main(String[] args){
        B obj = new B();
    }
}
