class fractions{
    private int num;
    private int den;

    // Constructors
    public fractions(){
        this.num = 0;
        this.den = 1;
        System.out.println("Constructor 1 is called.");
    }
    public fractions(int a){
        this.num = a;
        this.den = 1;
        System.out.println("Constructor 2 is called.");
    }
    public fractions(int a, int b){
        this.num = a;
        this.den = b;
        System.out.println("Constructor 3 is called.");
    }
    public fractions(fractions f){
        this.num = f.num;
        this.den = f.den;
        System.out.println("Copy Constructor is called.");
    }

    // Copy Method
    public void copy(fractions obj){
        this.num = obj.num;
        this.den = obj.den;
        System.out.println("Fraction Copied.");
    }
    // Show Method
    public void show(){
        System.out.println("The Fraction is "+this.num+"/"+this.den);
    }

    void add (fractions obj){
        this.num = this.num*obj.den + this.den*obj.num;
        this.den = this.den*obj.den;
        System.out.println("The Fraction is "+this.num+"/"+this.den);
    }

    public boolean isEqual (fractions ob){
        if ((this.num*ob.den) == (ob.num/this.den)){
            return true;
        }
        else{
            return false;
        }
    }
}

class Test{
    public static void main(String[] args) {
        System.out.println();
        fractions f1 = new fractions();
        f1.show();
        System.out.println();
        fractions f2 = new fractions(5);
        f2.show();
        System.out.println();
        fractions f3 = new fractions(3,5);
        f3.show();
        System.out.println();
        fractions f4 = new fractions(f3);
        f4.show();
        System.out.println();
        System.out.println("The copied method is called");
        f2.copy(f4);

        System.out.println();
        System.out.println("The fractions are: ");
        f2.show();
        f3.show();
        System.out.println("The Added Fraction is: ");
        f3.add(f2);

        System.out.println("*************");
        f1.show();
        f2.show();
        if (f1.isEqual(f2)){
            System.out.println("Equal");
        }
        else{
            System.out.println("Not Equal");
        }
    }
}
