/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exercicico2aularodrigo;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class Exercicico2AulaRodrigo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Leitura dos dados
        System.out.print("Digite o seu nome: ");
        String nome = scanner.nextLine();

        System.out.print("Digite a sua idade: ");
        int idade = scanner.nextInt();
        scanner.nextLine(); 

        System.out.print("Digite o seu e-mail: ");
        String email = scanner.nextLine();

        // 2. Exibição dos dados formatados
        System.out.println("\n--- DADOS CADASTRADOS ---");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("E-mail: " + email);

        scanner.close();
    }
}
