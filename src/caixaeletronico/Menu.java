package caixaeletronico;

public class Menu {
   private int opcao;
    private Calculos calc;
    private ConversorNumeros converte;
    private EntradaSaidaDados io;
    
    public Menu(){
        this.opcao = -1; 
        this.calc = new Calculos();
        this.converte = new ConversorNumeros();
        this.io = new EntradaSaidaDados();
    }
    
    public void executarCalculo(){
        do{
        this.executaMenuPrincipal();
        this.avaliaOpcaoRecolhida();
        }while (opcao != 0);
    }
    
    private void executaMenuPrincipal(){
        String mensagemMenu = "Selecione uma opção:"
                + "\n 1 - Saque"
                + "\n 2 - Depósito"
                + "\n 3 - Saldo"
                + "\n 0 - Sair";
        String entradaDados = io.EntradaDados(mensagemMenu);
        this.opcao = converte.StringToInt(entradaDados);
    }
    
    private void avaliaOpcaoRecolhida(){
        String saida;
        double num1 = 0, tot = 0;
        
        if(this.opcao == 1){
            String mensagemEntrada = "Digite o valor do saque:";
            num1 = converte.StringToDouble(io.EntradaDados(mensagemEntrada));
            calc.setNumero01(num1);
        }
        if(this.opcao == 2){
            String mensagemEntrada = "Digite o valor do depósito:";
            num1 = converte.StringToDouble(io.EntradaDados(mensagemEntrada));
            calc.setNumero01(num1);
        }
        
        
        switch (this.opcao){
            case 0:
                io.SaidaDados("Obrigado pela preferência. Até breve!");
            break;
            case 1:
               calc.Saque(num1, tot);
            break;
            case 2:
               calc.Deposito(num1, tot);
            break;
            case 3:
               calc.Saldo(tot);
               saida = "Seu saldo é: " + calc.getTotal();
               io.SaidaDados(saida); 
            break;
            default:
                io.SaidaDados("Opção inválida! Escolha uma opção disponível");
            break;
        }
    } 
}
