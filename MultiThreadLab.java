class NumberPrinter implements Runnable {
    private String threadName;

    NumberPrinter(String name) {
        threadName = name;
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(threadName + " prints: " + i);
        }
    }
}

public class MultiThreadLab {
    public static void main(String[] args) {
        NumberPrinter obj1 = new NumberPrinter("Thread-1");
        NumberPrinter obj2 = new NumberPrinter("Thread-2");

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();
    }
}