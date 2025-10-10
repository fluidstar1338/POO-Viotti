/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.fatecavaliacao.atividade;

/**
 *
 * @author WINDOWS
 */
public class Higiene extends Produto {
    public String uso;
    
    public Higiene() {
    
    }
    
    public Higiene (String descricao, float preco) {
        super(descricao, preco);
    }
    
    public String getUso() {
        return uso;
    }
    
    public void setUso(String uso) {
        this.uso = uso;
    }
}
