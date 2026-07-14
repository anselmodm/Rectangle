//@ADM_09APR2026 Exercicio Módulo 1: JAVA. Tema 6 - Tarefa3: Retangulo
public class Retangulo {
    private double base;

    private double altura;
    private double area;
    private double perimetro;
    private boolean quadrado;
    private double temp;

    //Construtor sem argumentos
    public Retangulo() {

    }

    //Construtor com argumentos
    public Retangulo(double base, double altura) {

        this.base = Math.abs(base);
        this.altura = Math.abs(altura);
    }


    //gets e sets


    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    // Metodo quadrado
    boolean Quadrado() {
        if (base == altura) {
            quadrado = true;

        } else {
            quadrado = false;
        }
        return quadrado;


    }

    //Metodo Area
    double Area() {

        area = (base * altura);

        return (area);
    }

    //Metodo Perimetro
    double Perimetro() {

        perimetro = (2 * base + 2 * altura);

        return (perimetro);
    }

    //Metodo girar 90 graus
    void Girar() {
        System.out.println("Na posição original, base: " + base + " e Altura: " + altura);
        temp = base;
        base = altura;
        altura = temp;
        System.out.println("Depois de girar 90 graus,  base: " + base + " e Altura: " + altura);
    }

}
