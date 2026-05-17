public class NewThread2  implements Runnable{

    private Integer check;

    NewThread2(Integer check){
        this.check = check;
    }

    @Override
    public void run() {
        for(int i = 0 ; i < 10 ; i++) {
            synchronized (check) {
                if (check == 0) {
                    try {
                        this.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                System.out.println("World");
                check = 1;
                new NewThread1(1);
                notifyAll();
            }
        }
    }


}
