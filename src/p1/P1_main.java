package p1;

public class P1_main {
    public static void main(String[] args) {
        multFrac(1,2,3,4);
        multFrac(new Bruch(1,2),new Bruch(3,4));
        System.out.println(new Bruch(1,2).toString());
        Bruch b = new Bruch(1,2);
        System.out.println(b);
    }

    public static void multFrac(int z1, int n1, int z2, int n2){
        System.out.println(z1*z2 +":"+ n1*n2);
    }

    public static void multFrac(Bruch b1, Bruch b2){
        System.out.println(b1.z * b2.z + ":" + b1.n * b2.n);
    }
}
