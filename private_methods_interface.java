interface A{
    private void show(){
         System.out.println("AAA");
    }
    default void display(){
        show();
        System.out.println("Displayed.");
    }
}

class B implements A{

}

class Test{
    public static void main(String[] args) {
        B obj = new B();
        //obj.show();
        obj.display();
    }
}
