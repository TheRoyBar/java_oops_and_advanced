/*
class A{
    static int mult(int x, int y){
        return (x*y);
    }
}

class B{
    public static void main(String[] args) {
        A obj1 = new A();
        System.out.println(obj1.mult(2,4));
    }
}
*/

// Nested Static Class


class A{
    private static int data =100;
    static class B{
        void show(){
            System.out.println("The value of "+data);
        }
    }
}
/*
class Test{
    public static void main(String[] args) {
        A.B obj1 = new A.B();
        obj1.show();
    }
}
*/

class Test{
    static{
        System.out.println("AAHDUOSHA");
    }
    public static void main(String[] args) {
        System.out.println("IBFGIWEHR");
    }
}
