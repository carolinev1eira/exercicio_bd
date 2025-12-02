import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<Pessoa> lista = new ArrayList<>();

        String nome;
        String numero;
        String cidade;
        String uf;
        String ufMenuTela5;

        int opcao, menuTela2, menuTela3;

        while (true) { 
            System.out.println("-------------- TELA 01 --------------");
            System.out.println("1.Cadastrar");
            System.out.println("2.Listar");
            System.out.print("Escolha uma das opções: ");
            opcao = input.nextInt();
            input.nextLine(); // p dar enter

            if (opcao == 1) { // se o usuário digitou 1 (cadastrar)
                System.out.println("-------------- TELA 02 --------------");

                System.out.print("Nome: ");
                nome = input.nextLine();

                System.out.print("Número: ");
                numero = input.nextLine();

                System.out.print("Cidade: ");
                cidade = input.nextLine();

                System.out.print("UF: ");
                uf = input.nextLine();

                System.out.println("-------------- TELA 02 - MENU --------------");
                System.out.println("1.Salvar");
                System.out.println("2.Cancelar");
                System.out.print("Escolha uma das opções: ");
                menuTela2 = input.nextInt();
                input.nextLine();

                if (menuTela2 == 1) { // se o usuário escolher salvar (1)
                    lista.add(new Pessoa(nome, numero, cidade, uf));
                    System.out.println("Salvo com sucesso!");
                } else {
                    System.out.println("Cancelado.");
                }
            }

            else if (opcao == 2) { // se o usuário escolheu listar (2)
                System.out.println("-------------- TELA 03 --------------");
                System.out.println("1.Mostrar todos");
                System.out.println("2.Filtrar por UF");
                System.out.print("Escolha uma das opções: ");
                menuTela3 = input.nextInt();
                input.nextLine();

                if (menuTela3 == 1) {
                    System.out.println("-------------- TELA 04 --------------");
                    if (lista.isEmpty()) { // se a lista estiver vazia
                        System.out.println("Nenhum cadastro foi salvo.");
                    } else {
                        for (Pessoa p : lista) { // para cada objeto Pessoa p da lista
                            System.out.println("Nome: " + p.nome);
                            System.out.println("Número: " + p.numero);
                            System.out.println("Cidade: " + p.cidade);
                            System.out.println("UF: " + p.uf);
                            System.out.println();
                        }
                    }
                }

                else if (menuTela3 == 2) {
                    System.out.println("-------------- TELA 05 --------------");
                    System.out.print("Digite a UF que você deseja: ");
                    ufMenuTela5 = input.nextLine();

                    System.out.println("-------------- RESULTADO --------------");

                    boolean achou = false; // se ele achar, muda p true

                    for (Pessoa p : lista) {
                        if (p.uf.equalsIgnoreCase(ufMenuTela5)) { // compara textos ignorando maísuculas e minúsculas (ba = BA)
                            System.out.println("Nome: " + p.nome);
                            System.out.println("Número: " + p.numero);
                            System.out.println("Cidade: " + p.cidade);
                            System.out.println("UF: " + p.uf);
                            System.out.println();
                            achou = true;
                        }
                    }

                    if (!achou) {
                        System.out.println("Nenhum cadastro foi encontrado com essa UF.");
                    }
                }

            } else {
                System.out.println("Opção inválida.");
            }

        }

    }
}
