package org.jhonicauan;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o numero do exercicio:");
        int opcao = scanner.nextInt();

        switch (opcao){
            case 1:
                exercicio1();
                break;
            case 2:
                exercicio2();
                break;
            case 3:
                exercicio3();
                break;
            case 4:
                exercicio4();
                break;
            case 5:
                exercicio5();
                break;
            case 6:
                exercicio6();
                break;
            case 7:
                exercicio7();
                break;
            case 8:
                exercicio8();
                break;
        }

    }

    static void exercicio1(){
        System.out.println("Bem-vindo ao Sistema de Geração de Jogadores!");
    }

    static  void exercicio2(){
        String nome = "Jhoni Cauan";
        String cargo = "Estagiario";
        Float salario = 820f;

        System.out.println("Nome:"+nome);
        System.out.println("Cargo:"+cargo);
        System.out.printf("Salario:%.2f\n",salario);
    }

    static  void exercicio3(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o nome do produto:");
        String nome = scanner.nextLine();

        System.out.println("Digite o codigo dele:");
        long codigo = scanner.nextLong();

        System.out.println("Digite o preço dele:");
        float preco = scanner.nextFloat();

        System.out.println("Digite true se ele esta em promoção ou false para se não:");
        boolean promocao = scanner.nextBoolean();

        System.out.printf("Nome:"+nome+"\ncodigo:"+codigo+"\npreco:%.2f\npromocao:"+promocao+"\n",preco);

        scanner.close();
    }

    static  void exercicio4(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um valor para um produto:");
        float valor = scanner.nextFloat();

        if(valor > 100){
            valor -= valor * 0.1f;
            System.out.printf("Valor final com desconto:%.2f\n",valor);
        }else {
            System.out.printf("Valor final sem desconto:%.2f\n", valor);
        }
        scanner.close();
    }

    static void exercicio5(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite uma idade:");
        int idade = scanner.nextInt();
        String categoria = "";
        if(idade < 12) categoria = "Criança";
        else if(idade< 18) categoria = "Adolescente";
        else categoria = "Adulto";
        System.out.println("Categoria:"+categoria);
        scanner.close();
    }

    static void exercicio6(){
        float[] notas = new float[5];
        float soma = 0f;
        Scanner scanner = new Scanner(System.in);
        for(int i = 0;i<=4;i++){
            System.out.print("Digite uma nota:");
            notas[i] = scanner.nextFloat();
            soma += notas[i];
        }
        for(int i = 0;i<=4;i++){
            System.out.print(notas[i]+" ");
        }
        System.out.printf("\nMedia:%.2f\n",(soma / notas.length));
        scanner.close();
    }

    static void exercicio7(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite seu peso:");
        float peso = scanner.nextFloat();
        System.out.println("Digite sua altura:");
        float altura = scanner.nextFloat();
        float imc = calcularIMC(peso,altura);
        System.out.printf("O imc foi:%.2f\n",imc);
        scanner.close();
    }

    static  void exercicio8(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite seu nome:");
        String nome = scanner.nextLine();
        System.out.println("Numero de letras:"+nome.length());
        System.out.println("Todo maiusculo:"+nome.toUpperCase());
        System.out.println("Contem Silva:"+nome.toUpperCase().contains("SILVA"));
    }

    static float calcularIMC(float peso,float altura){
        return peso / (altura*altura);
    }

}