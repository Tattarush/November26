package day28.three;

public class Main {
    public static void main(String[] args) {

        Test test = new Test();

        test.setStart(100);
        for (int i = 0; i < 5; i++) {
            System.out.println(test.getNext());
        }
        test.reset();

        System.out.println(test.getNext());
    }
}


class Test implements Impl {

   int start = 0;
   int val = 0;


    @Override
    public void setStart(int x) {
        start = x;
        val = x;
    }

    @Override
    public int getNext() {

        return val += 2;
    }

    @Override
    public void reset() {
        start = 0;
        val = 0;
    }
}