package day28.three;

public class Main {
    public static void main(String[] args) {

        First first = new First();
        Second second = new Second();
        Impl ob;


        ob = first;
        ob.setStart(100);
        for (int i = 0; i < 5; i++) {
            System.out.println(ob.getNext());
        }
        System.out.println("меняем объект");

        ob = second;

        for (int i = 0; i < 5; i++) {
            System.out.println(ob.getNext());
        }
    }
}


class First implements Impl {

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

class Second implements Impl {

    int start = 0;
    int val = 0;


    @Override
    public void setStart(int x) {
        start = x;
        val = x;
    }

    @Override
    public int getNext() {

        return val += 4;
    }

    @Override
    public void reset() {
        start = 0;
        val = 0;
    }
}