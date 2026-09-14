import java.nio.channels.Pipe.SourceChannel;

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
        f2.show();
    }
}
