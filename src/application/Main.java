package application;


import entities.Retangulo;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Retangulo r = new Retangulo();

  System.out.println("Digite a largura e altura: ");
  r.largura =  sc.nextDouble();
  r.altura =  sc.nextDouble();

  System.out.printf("AREA = %.2f%n", r.area());
  System.out.printf("PERIMETRO = %.2f%n", r.perimetro());
  System.out.printf("DIAGONAL = %.2f%n", r.diagonal());

sc.close();
    }
}