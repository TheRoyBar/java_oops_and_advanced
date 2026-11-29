class SingleTone{
    private static SingleTone stw;
    private int val;
    private SingleTone(int x){
        this.val = x;
        System.out.println("SingleTone Object is created: "+val);
    }
    static SingleTone getInstance(int n){
        if (stw == null){
            stw = new SingleTone(n);
        }
        return stw;
    }
}

class TestSingle{
    public static void main(String[] args){
        SingleTone obj1 = SingleTone.getInstance(55);
        SingleTone obj2 = SingleTone.getInstance(66);
        SingleTone obj3 = SingleTone.getInstance(77);
        System.out.println(obj1 == obj2);

    }
}
