class Person{
    void Display(){
        System.out.println("AAA");
    }
}
interface Student{
    void study();
}
interface Sports{
    void play();
}
class A extends Person implements Student, Sports{
    public void study(){
        System.out.println("OOPS");
    }
    public void play(){
        System.out.println("Chess and Cricket");
    }
}
class Test{
    public static void main(String[] args) {
        A obj = new A();
        obj.Display();
        obj.study();
        obj.play();
    }
}
