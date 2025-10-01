/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package br.com.fatec;

/**
 *
 * @author WINDOWS
 */
public class Principal {

    public static void main(String[] args) {
        
        Cargo c1 = new Cargo();
        c1.setDescricao("Supervisor de expedicao");
        c1.setGratificacao(10); //este cargo em 10% de gratificacoes
        
        //instanciando os objetos
        Funcionario f1 = new Funcionario(c1);
        
        //atribuir dados para o objeto
        f1.setMatricula(547);
        f1.setNome("Carlinhos");
        f1.setSalario(500.0f);
        
        //criar um objeto filho
        Filho filho = new Filho("Maria");
        //colocar dados do filho
        filho.setIdade(23);
        
        //inserir objeto criar dentro de Funcionario
        f1.setFilho(filho);
        
        //chamando construtores
        Funcionario f2 = new Funcionario(123, "Vivian");
        f2.setSalario(2300.50f);
        
        //exibindo os dados
        System.out.println("Nome: "+ f1.getNome());
        System.out.println("Matricula: "+ f1.getMatricula());
        System.out.println("Salario: "+ f1.getSalario());
        
        //chamar os metodos
        System.out.println("Valor do INSS: " + f1.CalcularINSS());
        System.out.println("Salário Liquido: " + f1.salarioLiquido());
        
        //exibindo os dados de f2
        System.out.println("Nome: "+ f2.getNome());
        System.out.println("Matricula: "+ f2.getMatricula());
        System.out.println("Salario: "+ f2.getSalario());
        
        //chamando metodos
        System.out.println("Valor do INSS: " + f2.CalcularINSS());
        System.out.println("Salário Liquido: " + f2.salarioLiquido());
        
        //mostrar os dados do filho
        System.out.println("Nome do Filho: " + f1.getFilho().getNome());
        System.out.println("Idade do Filho: " + f1.getFilho().getIdade());
        
        //trocando o nome do filho
        f1.getFilho().setNome("Claudio");
        
        //mostrar os dados de Filho atraves do objeto filho mesmo
        System.out.println("Filho....: " + filho.getNome());
        
        
    }
}
