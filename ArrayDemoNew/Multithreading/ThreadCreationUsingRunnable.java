package ArrayDemoNew.Multithreading;

public class ThreadCreationUsingRunnable implements Runnable{
    public void run(){
//        System.out.println("Thread is starting using runnable");
        System.out.println(Thread.currentThread().getName());
    }
}
class Main1{
    public static void main(String[] args) {
        ThreadCreationUsingRunnable t1=new ThreadCreationUsingRunnable();
        Thread t=new Thread(t1);
        System.out.println(t.getState()+" 1");
        t.run();
        System.out.println(t.getState()+" 2");
        t.start();
        System.out.println(t.getState()+" 3");
    }
}