package ArrayDemoNew.Multithreading;

public class Mythread extends Thread{

    public void run(){
        System.out.println("Thread is starting");
    }
}
class Main{
    public static void main(String[] args) {
        Mythread t1=new Mythread();
        t1.start();
    }
}
