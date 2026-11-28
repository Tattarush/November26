package day28.two;

public class Main {
    public static void main(String[] args) {

        Test test = new Test();
        test.identification();
        test.secondID();
    }
}


class Test implements Frist, Second {

    @Override
    public void identification() {
        System.out.println("Test first id");
    }

    @Override
    public void secondID() {
        System.out.println("Test second id");
    }
}


