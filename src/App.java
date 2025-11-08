public class App {
    public static void main(String[] args) throws Exception {
        int altura = Integer.parseInt(
                System.console().readLine("Por favor, introduzca la altura (número impar mayor o igual a 5): "));

        if (altura >= 5) {
            for (int i = 1; i <= altura; i++) {
                for (int j = 1; j <= 6; j++) {
                    if (i == 1 || i == altura / 2 + 1 || i == altura || j == 1 || j == 6) {
                        System.out.print("M");
                    } else {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
        } else {
            System.out.println("La altura introducida no es correcta.");
        }
    }
}
