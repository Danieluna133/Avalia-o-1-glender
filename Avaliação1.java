package avaliação1;

import java.util.Scanner;

public class Avaliação1 {

    public static void main(String[] args) {
        // Scanner para ler o teclado
        Scanner ler = new Scanner(System.in);
        
        int[][] sala = new int[6][8];
        int op = 0;

        // zerando a matriz (0 = cadeira livre)
        for (int l = 0; l < 6; l++) {
            for (int c = 0; c < 8; c++) {
                sala[l][c] = 0;
            }
        }

        // loop principal do menu
        do {
            System.out.println("\n... Reserva de Cinema ...");
            System.out.println("1 - Reservar assento");
            System.out.println("2 - Cancelar reserva");
            System.out.println("3 - Ver mapa da sala");
            System.out.println("4 - Estatisticas");
            System.out.println("5 - Sair");
            System.out.print("Escolha: ");
            op = ler.nextInt();

            if (op == 1) {
                System.out.print("Qual a fileira (1 a 6)? ");
                int f = ler.nextInt();
                System.out.print("Qual o assento (1 a 8)? ");
                int a = ler.nextInt();
                
                // valida se o numero digitado ta no limite da matriz
                if (f > 0 && f <= 6 && a > 0 && a <= 8) {
                    if (sala[f - 1][a - 1] == 0) {
                        sala[f - 1][a - 1] = 1; // 1 = cadeira ocupada
                        System.out.println("Reserva feita com sucesso!");
                    } else {
                        System.out.println("Aviso: Esse lugar ja esta ocupado.");
                    }
                } else {
                    System.out.println("Fileira ou assento nao existe.");
                }
                
            } else if (op == 2) {
                System.out.print("Qual fileira quer cancelar? ");
                int f = ler.nextInt();
                System.out.print("Qual assento quer cancelar? ");
                int a = ler.nextInt();
                
                if (f > 0 && f <= 6 && a > 0 && a <= 8) {
                    if (sala[f - 1][a - 1] == 1) {
                        sala[f - 1][a - 1] = 0;
                        System.out.println("Reserva cancelada.");
                    } else {
                        System.out.println("Esse lugar ja estava vazio.");
                    }
                } else {
                    System.out.println("Valor invalido.");
                }
                
            } else if (op == 3) {
                System.out.println("\nMapa do cinema:");
                for (int l = 0; l < 6; l++) {
                    for (int c = 0; c < 8; c++) {
                        System.out.print(sala[l][c] + " ");
                    }
                    System.out.println(); // pula linha depois de cada fileira
                }
                
            } else if (op == 4) {
                int qtdLivres = 0;
                int qtdOcupados = 0;
                
                // passa por tudo pra contar
                for (int l = 0; l < 6; l++) {
                    for (int c = 0; c < 8; c++) {
                        if (sala[l][c] == 0) {
                            qtdLivres++;
                        } else {
                            qtdOcupados++;
                        }
                    }
                }
                
                // calculando a porcentagem (usando cast pra double)
                double porc = ((double) qtdOcupados / 48) * 100;
                
                System.out.println("\nLivres: " + qtdLivres);
                System.out.println("Ocupados: " + qtdOcupados);
                System.out.printf("Ocupacao da sala: %.2f%%\n", porc);
                
            } else if (op == 5) {
                System.out.println("Saindo do sistema...");
            } else {
                System.out.println("Opcao incorreta, tenta de novo.");
            }

        } while (op != 5);
        
        ler.close();
    }
}