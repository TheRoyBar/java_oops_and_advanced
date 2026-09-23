class A{
    private static int count=0;
    A(){
        count +=1;
        System.out.println(count);
    }
    static void show(){
        System.out.println("Count value: "+count);

    }
}

class B{
    public static void main(String [] args){
        A obj1 = new A();
        A obj2 = new A();
        A obj3 = new A();
        // A.show();
    }
}
