class complex{

    private int real;
    private int img;

    public complex(){
        this.real = 0;
        this.img = 0;
        System.out.println("Constructor 1 is called.");
    }

    public complex(int r){
        this.real = r;
        this.img = 0;
        System.out.println("Constructor 2 is called.");
    }

    public complex(int r, int d){
        this.real=r;
        this.img=d;
    }
}
