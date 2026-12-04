class A{
    protected int ax;
    A(int x){
        ax =x;
        System.out.println("Constructor A "+ax);
    }
    void show(int a){
        System.out.println("AAAAAAA");
    }
}

class B extends A{
    protected int ax;
    B(int y){
        super(y);
        this.ax = y;
        System.out.println("Constructor-B "+bx);
    }
    void show(){
        System.out.println("BBBBBBB");
    }
}

class tet{
    public static void main(String[] args){
        B obB = new B(10);
        obB.show();
    }
}

// Method Overwriting, depends on Type, Order and Number of Arguments
// Method Overriding only in Inheritance
