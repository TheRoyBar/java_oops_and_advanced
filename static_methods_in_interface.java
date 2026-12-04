interface A{
    static int Add(int a, int b){
        return (a,b);
    }
}

class Test{
    public static void main(String[] args) {
        System.out.println(A.Add(10,20));
    }
}
