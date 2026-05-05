package Demo;

public class Demo3 {

        static int counter = 0;

        public static synchronized void increment() {
            counter++;
        }

        public static void main(String[] args) throws InterruptedException {

            Thread t1 = new Thread(() -> {
                for ( int i = 0; i < 10000; i++) increment();
            });

            Thread t2 = new Thread(() -> {
            for ( int i = 0; i < 10000; i++) increment();
            });



            t1.start();
            t2.start();
            t1.join();
            t2.join();

            System.out.println("Result:   " + counter);
            System.out.println("Expected: 20000");
        }

    }

