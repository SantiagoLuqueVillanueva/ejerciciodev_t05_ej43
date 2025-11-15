public class App {
    public static void main(String[] args) throws Exception {
        int numeroIntroducido = Integer.parseInt(System.console().readLine("Por favor, introduzca un número entero positivo: "));
        int posicionIntroducida = Integer.parseInt(System.console().readLine("Introduzca la posición a partir de la cual quiere partir el número: "));

        int numero = numeroIntroducido;
        int volteado = 0;

        while (numero != 0) {
            volteado = (volteado * 10) + (numero % 10);
            numero /= 10;
        }

        int primeraMitad = 0;

        for (int i = 0; i < posicionIntroducida - 1; i++) {
            primeraMitad = (primeraMitad * 10) + (volteado % 10);
            volteado /= 10;
        }
        
        int segundaMitad = 0;

        while (volteado != 0) {
            segundaMitad = (segundaMitad * 10) + (volteado % 10);
            volteado /= 10;
        }

        System.out.printf("Los números partidos son el %d y el %d.", primeraMitad, segundaMitad);
    }
}
