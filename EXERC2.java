import javax.swing.JOptionPane;
public class EXERC2 {
    public static void main (String args[]){
        double salario, reajuste;
        salario = Double.parseDouble(JOptionPane.showInputDialog("Digite o valor do salário a ser reajustado:"));
        reajuste = salario * 1.15;
        JOptionPane.showMessageDialog(null, "O salário reajusta é: " + reajuste);
    }
    
}
