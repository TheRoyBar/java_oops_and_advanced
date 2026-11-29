class A{
    int i,j;
    void show(){
        System.out.println("Value: "+i+" "+j);
    }
}

class B extends A{
    int k;
    void Add(){
        System.out.println("Sum: "+(i+j+k));
    }
}

class TestInherit{
    public static void main(String[] args){
        B obj1 = new B();
        obj1.i=10;
        obj1.j=20;
        obj1.k=30;
        obj1.Add();
    }
}
