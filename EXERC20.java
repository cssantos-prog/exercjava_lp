import javax. swing.*;
public class EXERC20 {
    public static void main (String Args[]){
        double A, B, C, delta, raizunica, raiz1, raiz2;
        A = Double.parseDouble(JOptionPane.showInputDialog("Digite o valor de A da equação de 2°: "));
        B = Double.parseDouble(JOptionPane.showInputDialog("Digite o valor de B da equação de 2°: "));
        C = Double.parseDouble(JOptionPane.showInputDialog("Digite o valor de C da equação de 2°: "));
        delta = Math.pow(B,2) -4 * A * C;
        if (delta < 0) {
            JOptionPane.showMessageDialog(null, "A equação não possui raízes reais.");            
        }
        else {
            if (delta == 0) {
                raizunica = -B / (2 * A);
                JOptionPane.showMessageDialog(null, "A equação possui raiz única no valor de: " + raizunica);
            }
            else {
                raiz1 = -B + Math.pow(delta, 0.5)/(2 * A);
                raiz2 = -B - Math.pow(delta, 0.5)/(2 * A);
                JOptionPane.showMessageDialog(null, "A equação possui raízes distintas, nos valores de: " + raiz1 + " e " + raiz2 + ".");           
            }
        }
    }
    
}
