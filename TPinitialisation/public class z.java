public class z {
    public static void main(String[] args) {
        int x = 4, y = 10;
        x = y++; // post-increment

        System.out.print(x);
        System.out.print(y);

        x = ++y; // pre-increment

        System.out.print(x);
        System.out.print(y);
    }
}
