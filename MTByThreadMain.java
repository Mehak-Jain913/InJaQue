public class MTByThreadMain {

    public static void main(String[] args) throws InterruptedException {

        MTByThread t1 = new MTByThread();
        MTByThread t2 = new MTByThread();
        MTByThread t3 = new MTByThread();

        System.out.println(t1.isAlive());
        System.out.println(t2.isAlive());
        System.out.println(t3.isAlive());

        t1.setName("First Thread");
        t2.setName("Second Thread");
        t3.setName("Third Thread");

        t1.start();
        t2.start();
        t3.start();

        System.out.println(t1.isAlive());
        System.out.println(t2.isAlive());
        System.out.println(t3.isAlive());

        System.out.println(t1.getName());
        System.out.println(t2.getName());
        System.out.println(t3.getName());

        t1.join();
        t2.join();
        t3.join();

        System.out.println(t1.isAlive());
        System.out.println(t2.isAlive());
        System.out.println(t3.isAlive());

        System.out.println("Final Count: " + MTByThread.getCount());
    }
}