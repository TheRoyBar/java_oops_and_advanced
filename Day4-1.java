class Stack{
    private int[] data;
    private int max;
    private int top;

    Stack(int max){
        this.top =-1;
        this.max = max;
        this.data = new int[max];
        System.out.println("Constructor is called.");
    }

    void push(int n){
        if (top ==  max-1){
            System.out.println("Stack Overflowed.");
        }
        else{
            this.top++;
            this.data[top] = n;
            System.out.println("Value Added.");
        }
    }

    void pop(){
        if (top == -1){
            System.out.println("Stack Underflow");
        }
        else{
            this.top--;
            System.out.println("Value Removed.");
        }
    }

    void displaY(){
        System.out.println("Stack Elements");
        for (int i = 0; i<= top; i++){
            System.out.println(data[i]);
        }
    }
}

class Test{
    public static void main(String[] args) {
        Stack s1 = new Stack(4);
        s1.push(4);
        s1.push(5);
        s1.push(6);
        s1.push(7);
        s1.push(8);
        s1.pop();
        s1.pop();
        s1.displaY();
    }
}
