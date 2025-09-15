//THREADS VIA RUNNABLE INTERFACE
// Program 22: Demonstrating Threads by Implementing Runnable Interface in Java
//
// Java allows creating threads by implementing the Runnable interface.
// The Runnable interface requires implementing the run() method, which contains the thread code.
// Threads are created by passing Runnable objects to the Thread class constructor.
// This approach is preferred when the class already extends another class (since Java supports single inheritance).
// Thread.sleep(milliseconds) pauses a thread temporarily; InterruptedException must be handled.


public class p22 implements Runnable {

    public void run(){
        for(int i=1;i<=5;i++){
        System.out.println(Thread.currentThread().getName()+" - no- "+i);
        try{
            Thread.sleep(1000);
        }
        catch(InterruptedException e){
            System.out.println(e);
        }
        }
    }
    public static void main(String[] args) {
        p22 task1= new p22();
        p22 task2= new p22();

        Thread t1 = new Thread(task1);
        Thread t2 = new Thread(task2);

        t1.setName("Thread1");
        t2.setName("Thread2");

        t1.start();
        t2.start();

    }
}
