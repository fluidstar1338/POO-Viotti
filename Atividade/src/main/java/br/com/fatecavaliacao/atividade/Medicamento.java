/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.fatecavaliacao.atividade;

/**
 *
 * @author WINDOWS
 */
public class Medicamento extends Produto {
    public String princAtivo;
    public boolean TarjaPreta;
    
    public Medicamento() {
        
    }
    
    public Medicamento (String descricao, float preco) {
        super(descricao, preco);
    }
    
    public String getPrincAtivo() {
        return princAtivo;
    }
    
    public void setPrincAtivo(String princAtivo) {
        this.princAtivo = princAtivo;
    }
    
    public boolean getTarjaPreta() {
        return TarjaPreta;
    }
    
    public void setTarjaPreta(boolean TarjaPreta) {
        this.TarjaPreta = TarjaPreta;
    }
    
    @Override
    public void aumento (float valor, float preco) {
        valor = preco + (preco * 0.1f);
    }
}
