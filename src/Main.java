import java.util.Scanner;

//@ADM_09APR2026 Exercicio Módulo 1: JAVA. Tema 6 - Tarefa3: Retangulo
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Insira o valor da base: ");
        double base = Double.parseDouble(in.nextLine());
        System.out.println("Insira o valor da altura: ");
        double altura = Double.parseDouble(in.nextLine());

        //para usar o construtor sem argumentos
        Retangulo r2 = new Retangulo();
        r2.setBase(Math.abs(base));
        r2.setAltura(Math.abs(altura));
        System.out.println("É um quadrado? "+r2.Quadrado());
        System.out.println("A Área do retângulo é "+r2.Area());
        System.out.println("O Perímetro do retângulo é "+r2.Perimetro());
        r2.Girar();

        System.out.println(".............Com valores negativos...................." );
        System.out.println("............. base 16 e altura 21...................." );

        //para usar o construtor com argumentos
        Retangulo r1 = new Retangulo(-16,-21);
        System.out.println("É um quadrado? "+r1.Quadrado());
        System.out.println("A Área do retângulo é "+r1.Area());
        System.out.println("O Perímetro do retângulo é "+r1.Perimetro());
        r1.Girar();


    }

}