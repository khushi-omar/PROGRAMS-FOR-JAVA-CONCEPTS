// THREADS BY EXTENDING THREAD CLASS
// Program 21: Demonstrating Threads by Extending Thread Class in Java
//
// Java supports multithreading, allowing concurrent execution of multiple threads.
// One way to create a thread is by extending the Thread class and overriding the run() method.
// The start() method is used to begin execution of a thread, which internally calls run().
// Thread.sleep(milliseconds) pauses the thread temporarily, and InterruptedException must be handled.
// This program creates two threads running concurrently, printing numbers with delays.



public class p21 extends Thread {
    public void run(){
        for(int i=0;i<5;i++){
            System.out.println(Thread.currentThread().getName() + " - no- "+ i);
            try{
            Thread.sleep(1000);
            }
            catch(InterruptedException e){
                System.out.println("e");
            }
        }
    }
    public static void main(String[] args) {
        p21 t1= new p21();
        p21 t2= new p21();

        t1.setName("Thread1");
        t2.setName("Thread2");

        t1.start();
        t2.start();
    }
    
}
