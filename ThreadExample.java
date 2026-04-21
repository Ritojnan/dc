class MyThread extends Thread {

    MyThread(String name) {
        super(name);
    }

    public void run() {
        for (int i = 1; i <= 100; i++) {
            System.out.println(getName() + " running: Process P" + i);
            try {
                Thread.sleep(500);
            } catch (Exception e) {
            }
        }
    }
}

public class ThreadExample {
    public static void main(String[] args) {

        MyThread t1 = new MyThread("Node-1");
        MyThread t2 = new MyThread("Node-2");

        t1.start();
        t2.start();
    }
}