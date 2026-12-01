
class Calculater {

    public int add(int a, int b, int d) {
        int c = a + b + d;
        System.out.println(c);
        return c;
    }

    public int sub(int a1, int b1) {
        int c1 = a1 + b1;
        System.out.println(c1);
        System.out.println("Hello world");
        return c1;
    }

    public static void main(String[] args) {
        Calculater c = new Calculater();
        c.add(6, 9, 15);
        c.sub(10, 20);

    }
}
