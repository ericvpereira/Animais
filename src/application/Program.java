package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Cachorro;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Cachorro c1 = new Cachorro(null, null, 0, 0);

        c1.setNome("Chumbinho");
        c1.setCor("Marrom");
        c1.setAltura(0.40);
        c1.setPeso(0.30);

        System.out.println("Dados do Cachorro: ");
        System.out.println(c1.toString());

    }
}
