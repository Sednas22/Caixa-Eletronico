package caixaeletronico;

import javax.swing.JOptionPane;

public class EntradaSaidaDados {
    public String EntradaDados(String mensagemEntrada){
        return JOptionPane.showInputDialog(mensagemEntrada);
    }

    public void SaidaDados(String mensagemSaida){
        JOptionPane.showMessageDialog(null, mensagemSaida);
        }
    
}
