import javax.swing.*;
public class EXERC18 {
    public static void main (String Args[]){
        int num1, num2, difer;
        num1 = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro: "));
        num2 = Integer.parseInt(JOptionPane.showInputDialog("Digite outro número inteiro: "));
        
        if (num1 == num2){
            JOptionPane.showMessageDialog(null, "Não há diferença entre os números informados.");}
            else{
                if (num1 > num2){
                    difer = num1 - num2;
                    JOptionPane.showMessageDialog(null, "A diferença entre os números é de: " + difer);}
                        else{
                            difer = num2 - num1;
                            JOptionPane.showMessageDialog(null, "A diferença entre os números é de: " + difer);}
        }
    }}