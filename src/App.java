public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Numeros primos entre 2 y 100");
        boolean primo = true;
        for (int n = 2; n <= 100; n++) {
            primo = true;
            for (int i = 2; i < (n/2); i++) {
                if (n % i == 0) {
                    primo = false;
                }
            }
            if (primo) {
                System.out.print(n + " ");
            }
        }
    }
}
