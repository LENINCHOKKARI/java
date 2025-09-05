// class MyThread extends Thread {
//     public void run() {
//         System.out.println("Thread is running");
//     }
// }

// public class TheThread {
//     public static void main(String[] args) {
//         MyThread thread = new MyThread();
//         thread.start(); // Starts the thread
//     }
// }

// class MyRunnable implements Runnable {
//     @Override
//     public void run() {
//         System.out.println("Runnable thread is running");
//     }
// }

// public class TheThread {
//     public static void main(String[] args) {
//         MyRunnable runnable = new MyRunnable();
//         Thread thread = new Thread(runnable);
//         thread.start();
//     }
// }

// public class TheThread {
//     public static void main(String[] args) throws InterruptedException {
//         Thread thread = new Thread(() -> {
//             for (int i = 0; i < 5; i++) {
//                 System.out.println("Thread running: " + i);
//                 try { Thread.sleep(500); } catch (InterruptedException e) { e.printStackTrace(); }
//             }
//         });
//         thread.start();
//         thread.join(); // Wait for this thread to finish
//         System.out.println("Main thread continues");
//     }
// }

// class SharedResource {
//     void display(String message) {
//         synchronized (this) {
//             for (int i = 0; i < 5; i++) {
//                 System.out.println(message + " " + i);
//                 try { Thread.sleep(500); } catch (InterruptedException e) { e.printStackTrace(); }
//             }
//         }
//     }
// }

// public class TheThread {
//     public static void main(String[] args) {
//         SharedResource resource = new SharedResource();

//         Thread t1 = new Thread(() -> resource.display("Thread 1"));
//         Thread t2 = new Thread(() -> resource.display("Thread 2"));

//         t1.start();
//         t2.start();
//     }
// }


// import java.util.concurrent.ExecutorService;
// import java.util.concurrent.Executors;

// public class TheThread {
//     public static void main(String[] args) {
//         ExecutorService executor = Executors.newFixedThreadPool(2);

//         Runnable task1 = () -> System.out.println("Task 1 running");
//         Runnable task2 = () -> System.out.println("Task 2 running");

//         executor.execute(task1);
//         executor.execute(task2);

//         executor.shutdown(); // Gracefully shuts down the executor
//     }
// }




// public class TheThread extends Thread {
//   public static int amount = 0;

//   public static void main(String[] args) {
//     TheThread thread = new TheThread();
//     thread.start();
//     // Wait for the thread to finish
//     while(thread.isAlive()) {
//       System.out.println("Waiting...");
//     }
//     // Update amount and print its value
//     System.out.println("Main: " + amount);
//     amount++;
//     System.out.println("Main: " + amount);
//   }
//   public void run() {
//     amount++;
//   }
// }