package ArrayDemoNew.Multithreading.ExecutorFramework;
import java.util.concurrent.*;

public class RunnableCallable {
    public static void main(String[] args) {

        ExecutorService service = Executors.newFixedThreadPool(3);
//Here we have created runnable interface lambda expression which executes a task, but it cannot catch an exception even with try-catch

//            try {
//                service.execute(()->{
//                int x = 10 / 0;
//                });
//            }catch (Exception e){
//                System.out.println("e.getMessage()");
//            }

//        here we have created callable interface lambda which executes a task, and it can get caught with Future
        try{
            Future<Integer> future = service.submit(()->{
                return 10/0;
            });
            System.out.println(future.get());
        }catch (Exception e){
            System.out.println("error");
        }


        service.shutdown();
    }
}
