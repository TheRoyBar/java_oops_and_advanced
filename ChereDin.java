class A{

    int ax;

    A show(int n){
        this.ax = n;
        return this;
    }
    void display(){
        System.out.println("Output: "+ax);
    }
}

class Testing{
    public static void main(String [] args){
        A obj1 = new A();
        obj1.show(5).display();
    }
}
