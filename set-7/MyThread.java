class MyThread extends Thread {
    int start, end;

    MyThread(int s, int e) {
        start=s; end=e;
    }

    public void run() {
        for(int i=start;i<=end;i++)
            System.out.println(i);
    }
}

class Main24 {
    public static void main(String[] args) throws Exception {
        MyThread t1=new MyThread(1,100);
        MyThread t2=new MyThread(101,200);

        t1.start();
        t1.join();

        t2.start();
    }
}