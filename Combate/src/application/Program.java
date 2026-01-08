package application;

import entities.Champion;

import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite os dados do primeiro campeão: ");
        System.out.print("Nome: ");
        String name = sc.nextLine();
        System.out.print("Vida inicial: ");
        int life = sc.nextInt();
        System.out.print("Ataque: ");
        int attack = sc.nextInt();
        System.out.print("Armadura: ");
        int armor = sc.nextInt();
        Champion firstChampion = new Champion(name, life, attack, armor);

        System.out.println();
        System.out.println("Digite os dados do segundo campeão: ");
        sc.nextLine();
        System.out.print("Nome: ");
        name = sc.nextLine();
        System.out.print("Vida inicial: ");
        life = sc.nextInt();
        System.out.print("Ataque: ");
        attack = sc.nextInt();
        System.out.print("Armadura: ");
        armor = sc.nextInt();
        Champion secondChampion = new Champion(name, life, attack, armor);

        System.out.println();
        System.out.print("Quantos turnos você deseja executar? ");
        int shifts = sc.nextInt();

        for (int i = 1; i <= shifts && (firstChampion.getLife() != 0 && secondChampion.getLife() != 0); i++) {
            System.out.println();
            System.out.printf("Resultado do turno %d%n", i);
            firstChampion.takeDamage(secondChampion);
            secondChampion.takeDamage(firstChampion);
            System.out.println(firstChampion.status());
            System.out.println(secondChampion.status());
        }

        System.out.println();
        System.out.print("Fim do Combate");

        sc.close();
    }
}
