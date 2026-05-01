import com.Reserva.entity.Reserva;

import java.util.Scanner;

public class registroHotel {
    public static void main(String[] args) {
        //Inicialização de utilidades para melhor leitura do código
        Scanner input = new Scanner(System.in);
        Reserva[] reservas = new Reserva[10];
        int contador = 0;
        int opcaoMenu;

        //Início do programa: Menu principal com interações para selecionar a tarefa desejada;
        do {
            System.out.println("Olá, bem-vindo ao sistema de gerenciamento de quartos. Qual seria a operação desejada?\n");
            System.out.println("""
                    1. Registro de um novo cliente;
                    2. Listar quartos ocupados;
                    3. Pesquisa de cliente por nome;
                    4. Ordenar quartos ocupados por dias restantes de reserva;
                    5. Sair do sistema""");
            opcaoMenu = input.nextInt();
            switch (opcaoMenu) {
                case 1:
                    contador = registroCliente(reservas, contador, input);
                    break;
                case 2:
                    listarQuartos(reservas, contador);
                    break;
                case 3:
                    pesquisaCliente(reservas, contador, input);
                    break;
                case 4:
                    ordenaQuarto(reservas, contador);
                    break;
                case 5:
                    sairDoSistema();
                    break;
                default:
                    System.out.println("Opção inválida, insira uma opção de 1 à 5.");
            }
        } while (opcaoMenu != 5);

    }

    private static int registroCliente(Reserva[] reservas, int contador, Scanner input) {
        if (contador >= 10) {
            System.out.println("Limite de hóspedes atingido!!!");
            return contador;
        }
        input.nextLine();

        System.out.println("Para o cadastro de clientes precisaremos de algumas informações:\nInsira o nome do hóspede:");
        String nome = input.nextLine();
        boolean respostaQuarto = false;
        int tipoQuarto;
        do {
            System.out.println("Insira agora a qualidade do quarto (1 a 3)");
            tipoQuarto = input.nextInt();
            switch (String.valueOf(tipoQuarto)) {
                case "1", "2", "3":
                    respostaQuarto = true;
                    break;
                default:
                    System.out.println("Qualidade de quarto inválida, por favor insira um número de 1 à 3;");
            }
        } while (!respostaQuarto);
        int dias;
        do {
            System.out.println("Agora nos diga a quantidade de dias:");
            dias = input.nextInt();
            if(dias <= 0) {
                System.out.println("Número de dias inválido, favor inserir um valor maior ou igual a 1.");
            }
        } while (dias <= 0);
        reservas[contador] = new Reserva(nome, tipoQuarto, dias);
        contador++;
        System.out.println("Reserva cadastrada!");
        return contador;
        }


    private static void listarQuartos(Reserva[] reservas, int contador) {
        for (int i = 0; i<contador; i++) {
            System.out.println(reservas[i]);
        }
    }

    private static void pesquisaCliente(Reserva[] reservas, int contador, Scanner input) {
        boolean resposta = true;
        input.nextLine();
        do {
            System.out.println("Insira o nome do hóspede que deseja pesquisar:");
            String nome = input.nextLine();
            boolean encontrado = false;
            for (int i = 0; i < contador; i++) {
                if (reservas[i].getNomeHospede().equalsIgnoreCase(nome)) {
                    System.out.println(reservas[i]);
                    encontrado = true;
                }
            }
            if (!encontrado) {
                System.out.println("Cliente não encontrado no sistema! Você gostaria de tentar novamente?");
                String continuar = input.nextLine();
                if (continuar.equalsIgnoreCase("n")) {
                    resposta = false;
                }
            }
        } while (resposta);
    }

    private static void ordenaQuarto(Reserva[] reservas, int contador) {
        for (int i = 0; i < contador; i++) {
            for (int j = 0; j < contador; j++) {
                if(reservas[j].getDias() < reservas[j+1].getDias()) {
                    Reserva temp = reservas[j];
                    reservas[j] = reservas[j+1];
                    reservas[j+1] = temp;
                }
            }
        }
        System.out.println("Ordenação de quartos concluída!");
    }

    public static void sairDoSistema() {
        System.out.println("Obrigado por usar nosso sistema, tenha um ótimo dia!");
        System.exit(0);
    }
}
