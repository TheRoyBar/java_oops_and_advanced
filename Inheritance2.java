class A{
    int i;
}

class B extends A{
    int i; // Hides the parent 'i'
    B(int x){
        i=x;
        super.i = x+10;
    }
    void show(){
        System.out.println(super.i+" and sub: "+i);
    }
}

class Test{
    public static void main(String[] args) {
        B obj = new B(10);
        obj.show();
    }
}
