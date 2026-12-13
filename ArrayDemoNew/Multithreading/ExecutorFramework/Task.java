package ArrayDemoNew.Multithreading.ExecutorFramework;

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
    }
}
