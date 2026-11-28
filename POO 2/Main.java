//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        Ponto2D ponto = new Ponto2D();
        Circulo circulo = null;

        int opcao;

        do {
            System.out.println("\n===== MENU POO =====");
            System.out.println("1 - Criar ponto");
            System.out.println("2 - Mostrar ponto");
            System.out.println("3 - Mover ponto");
            System.out.println("4 - Calcular distancia entre pontos");
            System.out.println("5 - Criar circulo");
            System.out.println("6 - Mostrar circulo");
            System.out.println("7 - Inflar circulo");
            System.out.println("8 - Desinflar circulo");
            System.out.println("9 - Mover circulo");
            System.out.println("10 - Calcular area do circulo");
            System.out.println("0 - Sair");

            System.out.print("Escolha uma opcao: ");
            opcao = entrada.nextInt();

            switch (opcao) {

                case 1:
                    System.out.print("Digite X: ");
                    double x = entrada.nextDouble();

                    System.out.print("Digite Y: ");
                    double y = entrada.nextDouble();

                    ponto = new Ponto2D(x, y);

                    System.out.println("Ponto criado!");
                    break;

                case 2:
                    System.out.println("Ponto: " + ponto);
                    break;

                case 3:
                    System.out.print("Deslocamento X: ");
                    double dx = entrada.nextDouble();

                    System.out.print("Deslocamento Y: ");
                    double dy = entrada.nextDouble();

                    ponto.mover(dx, dy);

                    System.out.println("Novo ponto: " + ponto);
                    break;

                case 4:
                    System.out.print("Digite X do segundo ponto: ");
                    double x2 = entrada.nextDouble();

                    System.out.print("Digite Y do segundo ponto: ");
                    double y2 = entrada.nextDouble();

                    Ponto2D segundo = new Ponto2D(x2, y2);

                    System.out.println("Distancia: "
                            + ponto.distancia(segundo));
                    break;

                case 5:
                    System.out.print("Digite o raio: ");
                    double raio = entrada.nextDouble();

                    System.out.print("Centro X: ");
                    double cx = entrada.nextDouble();

                    System.out.print("Centro Y: ");
                    double cy = entrada.nextDouble();

                    Ponto2D centro = new Ponto2D(cx, cy);

                    circulo = new Circulo(raio, centro);

                    System.out.println("Circulo criado!");
                    break;

                case 6:
                    if (circulo != null) {
                        System.out.println(circulo);
                    } else {
                        System.out.println("Crie um circulo primeiro!");
                    }
                    break;

                case 7:
                    if (circulo != null) {
                        System.out.print("Valor para inflar: ");
                        double valor = entrada.nextDouble();

                        circulo.inflar(valor);

                        System.out.println("Novo raio: "
                                + circulo.getRaio());
                    } else {
                        System.out.println("Crie um circulo primeiro!");
                    }
                    break;

                case 8:
                    if (circulo != null) {
                        System.out.print("Valor para desinflar: ");
                        double valor = entrada.nextDouble();

                        circulo.desinflar(valor);

                        System.out.println("Novo raio: "
                                + circulo.getRaio());
                    } else {
                        System.out.println("Crie um circulo primeiro!");
                    }
                    break;

                case 9:
                    if (circulo != null) {
                        System.out.print("Deslocamento X: ");
                        double mx = entrada.nextDouble();

                        System.out.print("Deslocamento Y: ");
                        double my = entrada.nextDouble();

                        circulo.mover(mx, my);

                        System.out.println("Novo circulo: "
                                + circulo);
                    } else {
                        System.out.println("Crie um circulo primeiro!");
                    }
                    break;

                case 10:
                    if (circulo != null) {
                        System.out.println("Area: "
                                + circulo.calcularArea());
                    } else {
                        System.out.println("Crie um circulo primeiro!");
                    }
                    break;

                case 0:
                    System.out.println("Programa encerrado!");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);

        entrada.close();
    }
}

