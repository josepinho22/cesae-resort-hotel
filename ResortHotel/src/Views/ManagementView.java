package Views;

import Controllers.ManagementController;

import java.util.Scanner;

public class ManagementView {

    private ManagementController managementController;

    public ManagementView() {
        this.managementController = new ManagementController();
    }

    public void menu() {
        Scanner input = new Scanner(System.in);
        int opcao;

        do {

            System.out.println("\n\n***** Bem-vind@, não demores muito, há trabalho para fazer *****");
            System.out.println("1. Adicionar Nova Venda");
            System.out.println("2. Consultar Stock");
            System.out.println("0. Voltar");

            System.out.print("Opção: ");
            opcao = input.nextInt();

            switch (opcao) {
                case 1: // Adicionar Nova Venda
                    break;

                case 2: // Consultar Stock
                    break;

                case 0: // Voltar
                    System.out.println("Até à proxima ⍈");
                    break;

                default:
                    System.out.println("❌ Opção Inválida: " + opcao + " ❌");
                    break;
            }
        } while (opcao != 0);

    }
}