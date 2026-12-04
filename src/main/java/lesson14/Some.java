package lesson14;

public class Some {
    public synchronized void  a()
    {
        long threadId = Thread.currentThread().getId();
        System.out.println("ThreadId: " + threadId + " s.a() invoked!");
        System.out.println("ThreadId: " + Thread.currentThread().getId() + " about to sleep in a()");
        try {
            Thread.currentThread().sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("ThreadId: " + Thread.currentThread().getId() + " end of sleep in a()");
    }

    public static synchronized void b()
    {
        long threadId = Thread.currentThread().getId();
        System.out.println("ThreadId: " + threadId + " Some.b() invoked!");
        System.out.println("ThreadId: " + Thread.currentThread().getId() + " about to sleep in b()");
        try {
            Thread.currentThread().sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("ThreadId: " + Thread.currentThread().getId() + " end of sleep in b()");

    }

    public void c()
    {
        long threadId = Thread.currentThread().getId();
        System.out.println("ThreadId: " + threadId + " s.c() invoked!");
        System.out.println("ThreadId: " + Thread.currentThread().getId() + " about to sleep in c()");
        try {
            Thread.currentThread().sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("ThreadId: " + Thread.currentThread().getId() + " end of sleep in c()");
    }
}
