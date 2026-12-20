package ArrayDemoNew.Multithreading.ExecutorFramework;

class VirtualThread {
    public static void main(String[] args) {

        Thread thread = Thread.startVirtualThread(()-> {
            System.out.println(Thread.currentThread());
        });

        try {
            thread.join();
        }
        catch (Exception e){

        }
    }
}
