package Demo;

public class Demo1 {

    public static void main(String[] args) {
        runTask("Download A");
        runTask("Download B");
        runTask("Download C");
        System.out.println("All done.");
    }

    static void runTask(String name) {
        try {
            System.out.println(name + " started...");
            Thread.sleep(2000);
            System.out.println(name + " finished.");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}