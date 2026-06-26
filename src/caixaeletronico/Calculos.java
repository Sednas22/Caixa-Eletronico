package caixaeletronico;

import javax.swing.JOptionPane;

public class Calculos {
    private double numero01;
    private double total;
    
    public Calculos(){
        this(0,0);
    }
    
    public Calculos(double num01, double tot){
        this.numero01 = num01;
        this.total = tot;
    }
    

    public double getNumero01() {
        return numero01;
    }

    public void setNumero01(double numero01) {
        this.numero01 = numero01;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
    
    public void Saque(double num01, double tot){
        if(this.getTotal() == 0){
        JOptionPane.showMessageDialog(null,"Não há o que sacar!");
        }
        else if(this.getTotal() < this.getNumero01()){
        JOptionPane.showMessageDialog(null,"Saldo insuficiente!");
        }
        else{
        setTotal(this.getTotal() - this.getNumero01());
    }
    }
    
    public void Deposito(double num01, double tot){
        setTotal(this.getTotal() + this.getNumero01());
    }
    
    public void Saldo(double tot){
        setTotal(this.getTotal());
    }
}
