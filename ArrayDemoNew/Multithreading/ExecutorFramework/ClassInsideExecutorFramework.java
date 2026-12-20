package ArrayDemoNew.Multithreading.ExecutorFramework;

import java.util.concurrent.*;

public class ClassInsideExecutorFramework {
    public static void main(String[] args) {
        ThreadPoolExecutor executor = new ThreadPoolExecutor(2,5,10, TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(1));

//        We can directly use this ExecutorService interface. All the above things will be done by this interface
//        but if you need your own configuration then you can use this ThreadPoolExecutor class and there are two more
//        classes available in executor framework by which you can define your worker thread count maximum pool size how much time
//        it will be alive in seconds and the size of the queue in which the task will be waiting when all the threads are
//        occupied by other tasks
//        ExecutorService executorService = Executors.newFixedThreadPool(3);

        for (int i = 0; i < 5; i++) {
            int taskId = i;
            executor.execute(()->{
                System.out.println("Task " + taskId + " is performed by " + Thread.currentThread().getName());
            });
        }

        executor.shutdown();
    }
}
