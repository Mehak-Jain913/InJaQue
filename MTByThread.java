public class MTByThread extends Thread {
    private static int count = 0;

    public static synchronized void increment() {
        count++;
    }

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            increment();
        }
    }

    public static int getCount() {
        return count;
    }
}

// The main Thread ->Priority of the main thread is 5
// There are 10 priority levels in Java, ranging from 1 (MIN_PRIORITY) to 10
// (MAX_PRIORITY), with the default priority being 5 (NORM_PRIORITY).
// 2 Types of Threads:
// 1. User Thread: These threads are created by the user and are typically used
// for performing specific tasks. They can be set to run in the background or
// foreground and will keep the program running until they complete their task
// or are explicitly stopped.
// 2. Daemon Thread: These threads are typically used for background tasks that
// do not prevent

// setDaemon(true) -> Daemon Thread
// setDaemon(false) -> User Thread
// Daemon threads are typically used for tasks such as garbage collection, background monitoring, or other tasks that should not prevent the program from exiting. They will automatically terminate when all user threads have finished executing. User threads, on the other hand, will keep the program running until they have completed their tasks or are explicitly stopped.

//wait()
//notify()
//notifyAll()
//join()
//start()
//run()
