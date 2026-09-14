class A{

    A show(){
        System.out.println("Showing");
        return this;
    }
    void display(){
        System.out.println("Displaying");
    }
}

class Testing{
    public static void main(String [] args){
        A obj1 = new A();
        obj1.show().display();
    }
}
