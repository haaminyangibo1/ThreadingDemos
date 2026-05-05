package Demo;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Demo4 {

    public static void main(String[] args) {

        ExecutorService pool = Executors.newFixedThreadPool(3); //Create a new pool and assign an amount of threads

        //If I type that I am creating a pool of 3 resuable threads, and I assign it 6 different tasks
        //The pool will queue them and assign them when they are free
        //Have a go at assigning different numbers and seeing the performance change!
        //Also, this is what is happening underneath a lot of Java frameworks that let you handle things concurrently like Springboot.

        pool.submit(() -> runTask("Task 1"));
        pool.submit(() -> runTask("Task 2"));
        pool.submit(() -> runTask("Task 3"));
        pool.submit(() -> runTask("Task 4"));
        pool.submit(() -> runTask("Task 5"));
        pool.submit(() -> runTask("Task 6"));

        pool.shutdown();
        //Super important you do not forget to shut down the pool! otherwise you will use up too many resources!
    }

    static void runTask(String name) {
        try {
            System.out.println(name + " running on " + Thread.currentThread().getName()); // this code is great for debugging as it shows what thread it is working on. A good one to keep in mind!
            Thread.sleep(1500);
            System.out.println(name + " done.");
        } catch (InterruptedException e) { e.printStackTrace(); }
    }
}