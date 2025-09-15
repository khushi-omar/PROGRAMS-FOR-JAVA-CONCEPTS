// MULTITHREADING 
// Program 23: Demonstrating Multithreading with Synchronized Method in Java
//
// Multithreading allows multiple threads to run concurrently.
// Synchronization ensures that only one thread can access a critical section at a time,
// preventing race conditions when multiple threads share resources.



class table{
    synchronized void printtable(int n){
        for(int i=1;i<6;i++){
            System.out.println(n + "X" + i + " = " +(n*i));
            try{
                Thread.sleep(1000);
            }
            catch(InterruptedException e){
                System.out.println(e);
            }
        }
    }
}

class mythread1 extends Thread{
    table t;
    mythread1(table t){
        this.t=t;
    }
    public void run(){
        t.printtable(5);
    }
}

class mythread2 extends Thread{
    table t;
    mythread2(table t){
        this.t=t;
    }
    public void run(){
        t.printtable(2);
    }
}

class p23{
    public static void main(String[] args) {
        table obj = new table(); 

        mythread1 t1 = new mythread1(obj);
        mythread2 t2 = new mythread2(obj);

        t1.start();
        t2.start();
    }
}