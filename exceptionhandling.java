class Test{
    public static void main(String[] args) {
        int a =10,b=0,r;
        try{
            r=a/b;
            System.out.println(r);
        }
        catch(ArithmeticException e){
            System.out.println("Error"+e.getMessage());
        }
        finally{
            System.out.println("B");
        }
    }
}
