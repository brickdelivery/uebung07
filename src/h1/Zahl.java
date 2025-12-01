package h1;

public class Zahl {
    public boolean even, small, positive;
    public int num;

    public Zahl() {
        num = 111;
        setEven();
        setSmall();
        setPositive();
        System.out.println(even);
        System.out.println(small);
        System.out.println(positive);
    }

    public void setEven() {
        even = num % 2 == 0;
    }

    public void setSmall() {
        small = num < 100;
    }

    public void setPositive() {
        positive = num > 0;
    }
}
