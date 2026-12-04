interface vehicle{
    void start();
    default void stop(){
        System.out.println("Stopped.");
    }
}

class car implements vehicle{
    public void start(){
        System.out.println("Started.");
    }
    public void stop(){
        System.out.println("Never gonna give you up.");
    }
}

class Test{
    public static void main(String[] args) {
        car obj = new car();
        obj.start();
        obj.stop();
    }
}
