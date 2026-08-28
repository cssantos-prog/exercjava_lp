import javax.swing.*;
public class EXERC19 {
    public static void main (String Args[]){
        double num1, num2;
        num1 = Double.parseDouble(JOptionPane.showInputDialog("Digite um número real: "));
        num2 = Double.parseDouble(JOptionPane.showInputDialog("Digite outro número real: "));
        if (num1 > num2){
            JOptionPane.showMessageDialog(null, "O número maior entre os informados é: " + num1);
        }
        else{
            if (num2 > num1){
                JOptionPane.showMessageDialog(null, "O número maior entre os informados é: " + num2);    
            }
            else{
                if (num1 == num2){
                    JOptionPane.showMessageDialog(null, "Os números informados são iguais!");
                    }    
                    }
        }
    }
    
}
