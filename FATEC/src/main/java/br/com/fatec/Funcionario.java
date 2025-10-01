/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.fatec;

/**
 *
 * @author Aluno
 */
public class Funcionario {
    //Atributos encapsulados
    private String nome;
    private float salario;
    private int matricula;
    //agregacao
    private Filho filho;
    
    //composicao
    private Cargo cargo; //tem que usar o construtor
    
   
    
    //construtores
    /**
     * Cria o objeto Funcionario, com valores Defaults
     * PRECISA RECEBER O CARGO PARA A COMPOSICAO
     */
    public Funcionario(Cargo cargo) {
        nome = "A definir";
        matricula = 0;
        salario = 0.0f;
        //habilita a composicao
        this.cargo = cargo;
    }
    
    /**
     * 
     * @param nome : Nome do Funcionario
     * @param cargo : Cargo do Funcionario
     */
    public Funcionario(String nome, Cargo cargo) {
        this.nome = nome;
        this.cargo = cargo;
    }
    
    /**
     * 
     * @param matricula
     * @param salario
     * @param nome
     * @param cargo 
     */
    public Funcionario(int matricula, float salario, 
                       String nome, Cargo cargo) {
        //chama outro construtor
        this(nome, cargo);
        this.matricula = matricula;
        this.salario = salario;
    } 
    
    /**
     * Construtor que recebe os dados de cargo e cria o objeto Cargo
     * para formar a composicao dessa classe
     * @param descricao
     * @param gratificacao 
     */
    public Funcionario(String descricao, float gratificacao) {
        //cria uma instancia de cargo para fazer a composicao
        cargo = new Cargo(descricao, gratificacao);
    }
    
    /*construtor DEFAULT (sem parametro)- nao pode existir, pq assim
    nao existiria mais "composicao" e sim "agregacao"
    public Funcionario() {
    
    }
    */
       
    //construtores PARAMETRICOS
    public Funcionario(int matricula) {
        this.matricula = matricula;
    }
    
    //construtor PARAMÉTRICO
    public Funcionario (int matricula, String nome) {
        //chama outro construtor da propria classe
        this(matricula);
        
        this.nome = nome;
    }
    
    
    //metodos
    /**
     * Este metodo devolve o valor calculado do INSS
     * 
     * @return - Valor do INSS
     */
    public float CalcularINSS() {
        float aliquota;
        
        if (salario <= 1212) {
            aliquota = 7.5f;
        }
        else if (salario <= 2427.35) {
            aliquota = 9;
        }
        else if (salario <= 3641.03){
            aliquota = 12;
        }
        else {
            aliquota = 14;
        }
        
        return salario * (aliquota / 100);
    }
    
    /**
     * Calcula o salario liquido do funcionario
     * 
     * @return - salário liquido
     */
    
    public float salarioLiquido() {
        //devolve o valor do salario liquido
        return salario - CalcularINSS();
    }
    
    /**
     * Devolve o nome do filho
     * @return Nome do filho
     */
    public String nomeFilho() {
        return filho.getNome();
    }

    public int getMatricula() {
        return matricula;
    }
    
    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public float getSalario() {
        return salario;
    }
    
    public void setSalario(float salario) {
        this.salario = salario;
    }
    
    public Filho getFilho() {
        return filho;
    }
    
    public void setFilho(Filho filho) {
        this.filho = filho;
    }
    
    
}
