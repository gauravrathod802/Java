package ArrayDemoNew.Multithreading;

public class RaceCondition {
    int count=0;

//    void increment(){
//        count++;
//    }
//    use synchronised keyword to avoid race condition
    synchronized void increment(){
        count++;
    }

    public static void main(String[] args) throws InterruptedException{
        RaceCondition rc=new RaceCondition();
        Thread t1=new Thread(()->{
            for (int i = 0; i < 100000000; i++) {
                rc.increment();
            }
        });

        Thread t2=new Thread(()->{
            for (int i = 0; i < 100000000; i++) {
                rc.increment();
            }
        });
//        System.out.println(t1);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println(rc.count);

    }
}
