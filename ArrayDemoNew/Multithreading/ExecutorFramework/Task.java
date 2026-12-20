package ArrayDemoNew.Multithreading.ExecutorFramework;

//import jdk.nashorn.api.tree.ForInLoopTree;

import java.sql.SQLOutput;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Task {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(3);

//        No of task 5

        for (int i = 0; i < 5; i++) {
            int taskId = i;
            executorService.execute(()->{
                System.out.println("Task " + taskId + " is performed by " + Thread.currentThread().getName());
            });
        }
        executorService.shutdown();


        try{
            Thread.sleep(2000);
            System.out.println("------------Second executor service----------");
        }catch(InterruptedException e){

        }


        ExecutorService executorService1 = Executors.newFixedThreadPool(5);

        for (int i = 0; i < 6; i++) {
            int taskId1 = i;

            executorService1.execute(()->{
                System.out.println("2  Task "+ taskId1 + " is performed by "+ Thread.currentThread().getName());
            });
        }
        executorService1.shutdown();
    }
}
