package ArrayDemoNew.Multithreading;

public class Deadlock {
    static final Object lock1 = new Object();
    static final Object lock2 = new Object();

    public static void main(String[] args) {
        Thread t1 = new Thread(()->{
           synchronized (lock1){
               System.out.println("T1 locked lock1");

               synchronized (lock2){
                   System.out.println("T1 locked lock2");
               }
           }
        });


        Thread t2 = new Thread(()->{
           synchronized (lock2){
               System.out.println("T2 locked lock2");

               synchronized (lock1){
                   System.out.println("T2 locked lock1");
               }
           }
        });

        t1.start();
        t2.start();
    }
}

// Here Thread t1 has acquired lock1, but it requires lock2 which is acquired by thread t2 also Thread t2 requires lock1
// which is acquired by Thread t1.
