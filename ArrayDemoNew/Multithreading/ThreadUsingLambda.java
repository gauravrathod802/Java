package ArrayDemoNew.Multithreading;

public class ThreadUsingLambda {
    public static void main(String[] args) {
        Thread t=new Thread(()->{
            System.out.println("Thread is created");
            try {
                Thread.sleep(3000);
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        });
                System.out.println(t.getState());

        t.start();
    }
}
