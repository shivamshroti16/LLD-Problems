public class NewThread1  implements Runnable{

    private Integer check;

    NewThread1(Integer check){
        this.check = check;
    }

    @Override
    public void run() {
        for(int i = 0 ; i < 10 ; i++) {
            synchronized (check) {
                if (check == 1) {
                    try {
                        this.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                System.out.println("Hello");
                check = 0;
                new NewThread2(0);
                notifyAll();
            }
        }
    }


}
