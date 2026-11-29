class A{
    int ax;
}

class B extends A{
    int ax;
    B(int x){
        ax = x;
        super.ax = x+10;
    }
    void show(){
        System.out.println(ax+ ' '+ super.ax);
    }
}

class T2{
    public static void main(String[] args){
        B obj = new B(10);
        obj.show();
    }
}
