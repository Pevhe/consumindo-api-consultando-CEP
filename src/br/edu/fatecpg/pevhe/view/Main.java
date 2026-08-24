package br.edu.fatecpg.pevhe.view;

import br.edu.fatecpg.pevhe.model.Endereco;
import br.edu.fatecpg.pevhe.service.ConsomeApi;
import com.google.gson.Gson;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner scanner = new Scanner(System.in);
        Gson gson = new Gson();
        List<Endereco> historico = new ArrayList<>();

        int opcao;
        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Consultar CEP");
            System.out.println("2 - Ver Consultados");
            System.out.println("3 - Limpar Histórico");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // consumir quebra de linha

            switch (opcao) {
                case 1:
                    System.out.print("Digite o CEP: ");
                    String cep = scanner.nextLine();
                    String json = ConsomeApi.buscaEndereco(cep);
                    Endereco endereco = gson.fromJson(json, Endereco.class);
                    historico.add(endereco);
                    System.out.println("Endereço encontrado: " + endereco);
                    break;

                case 2:
                    System.out.println("\n=== Histórico de Consultas ===");
                    if (historico.isEmpty()) {
                        System.out.println("Nenhum CEP consultado ainda.");
                    } else {
                        for (Endereco e : historico) {
                            System.out.println(e);
                        }
                    }
                    break;

                case 3:
                    historico.clear();
                    System.out.println("Histórico limpo com sucesso!");
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }
}
