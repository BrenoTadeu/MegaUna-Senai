package br.com.senai.v2;

import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class MegaUnaApplication_v2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Jogo j1 = new Jogo();

        apresentarSaudacao();
        String gamer = coletarNome(sc);
        apresentarDesafio(gamer, j1.GetterAtempt());
        executarJogo(gamer, j1.GetterAtempt(), sc, j1.GetterRaffle());
        finalizarJogo();
    }
    public static void apresentarSaudacao(){
        System.out.println("Bem-vindo ao Mega Una da Turma S-164.");
    }

    public static String coletarNome(Scanner sc){
        String nome;
        System.out.println("Digite o seu nome para começar: ");
        nome = sc.next();
        sc.nextLine();
        return nome;
    }

    public static void apresentarDesafio(String nome, int tentativas){
        System.out.println("Olá "+ nome +" Nesse jogo um número será sorteado. \n Você é capaz de descobrir");
        System.out.println("Você poderá tentar " + tentativas + " vezes");
    }

    public static void executarJogo(String nome, int tentativas, Scanner sc, int valorSorteado){

        String resposta = "sim";
        do {
            tentativas--;
            try {
                System.out.println("Escolha um número de 1 a 100: ");
                int valorEscolhido = sc.nextInt();
                while (valorEscolhido > 100 || valorEscolhido < 1) {
                    System.out.println("Número digitado é maior do que pedido.");
                    valorEscolhido = sc.nextInt();
                }
                if (valorEscolhido == valorSorteado) {
                    System.out.println("Parabéns" + nome + " você acertou!!");
                    break;
                } else {
                    System.out.println("Errou! " + nome + " Não foi dessa vez");

                    if (tentativas > 0) {
                        System.out.println("Total de tentativas: " + tentativas);
                        System.out.println("Gostaria de tentar novamente? ");
                        resposta = sc.next();
                        while (!resposta.equalsIgnoreCase("sim") && !resposta.equalsIgnoreCase("não")) {
                            System.out.println("Precisa responder com \"sim\" ou \"não\"!");
                            resposta = sc.next();
                        }
                    } else {
                        System.out.println("Você não tem mais tentativas");
                        System.out.println("Número correto era " + valorSorteado);
                    }
                }
            } catch (InputMismatchException e) {
                System.out.println("Precisa informar um dado númerico");
                sc.nextLine();
                tentativas++;
            }


        } while (resposta.equalsIgnoreCase("sim") && tentativas > 0);
    }

    public static void finalizarJogo(){
        String nome = "Breno";
        System.out.println("Perdeu!!" + nome);
    }
}