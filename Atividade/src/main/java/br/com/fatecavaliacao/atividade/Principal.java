/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package br.com.fatecavaliacao.atividade;

/**
 *
 * @author João Victor
 */
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        Produto p1 = new Produto();
        Medicamento m = new Medicamento();

        System.out.println("=== Cadastro de Medicamento ===");
        System.out.print("Descrição: ");
        m.setDescricao(entrada.nextLine());
        
        System.out.print("Preço: ");
        m.setPreco(entrada.nextFloat());
        entrada.nextLine();

        System.out.print("Princípio ativo: ");
        m.setPrincAtivo(entrada.nextLine());

        System.out.print("É tarja preta?: ");
        m.setTarjaPreta(entrada.nextBoolean());
        entrada.nextLine();

        Higiene h = new Higiene();

        System.out.println("\n=== Cadastro de Produto de Higiene ===");
        System.out.print("Descrição: ");
        h.setDescricao(entrada.nextLine());

        System.out.print("Preço: ");
        h.setPreco(entrada.nextFloat());
        entrada.nextLine();

        System.out.print("Uso: ");
        h.setUso(entrada.nextLine());
        
        System.out.println("\n--- Medicamento Cadastrado ---");
        System.out.println("Descrição: " + m.getDescricao());
        System.out.println("Preço: " + m.getPreco());
        System.out.println("Princípio ativo: " + m.getPrincAtivo());
        System.out.println("Tarja preta: " + m.getTarjaPreta());

        System.out.println("\n--- Produto de Higiene Cadastrado ---");
        System.out.println("Descrição: " + h.getDescricao());
        System.out.println("Preço: " + h.getPreco());
        System.out.println("Uso: " + h.getUso());

        entrada.close();
    }
}