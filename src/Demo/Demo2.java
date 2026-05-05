package Demo;

public class Demo2 {

    public static void main(String[] args) {

        Thread t1 = new Thread( new MyTask("Download A"));
        Thread t2 = new Thread( new MyTask("Download B"));
        Thread t3 = new Thread( new MyTask("Download C"));

        t1.start();
        t2.start();
        t3.start();

    }

}

class MyTask implements Runnable {

    private String name;

    MyTask( String name){
        this.name = name;
    }


    public void run() {
        try {
            System.out.println(name + " started...");
            Thread.sleep(2000);
            System.out.println(name + " finished.");

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}