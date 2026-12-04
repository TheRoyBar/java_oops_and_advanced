interface A{
    int Age = 18; // public static final int Age = 18;
    String name = "Rohit"; // public static final name = "Rohit;
}
class Test {
    public static void main(String[] args) {
        System.out.println(A.Age);
        System.out.println(A.name);
    }
}
