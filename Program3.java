public class Program3 {
    public static void main(String[] args) {
        int a = 6; 
        if (a % 2 == 0) {
            a = a - 1;
        }
        for (int i = 1; i <= a; i += 2) {
            System.out.print(i + " ");
        }
    }
}
