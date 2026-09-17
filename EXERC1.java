//1.	Criar e coletar um vetor [50] inteiro. Calcular e exibir:
//a.	A média dos valores entre 10 e 200;
//b.	A soma dos números ímpares.

import javax.swing.JOptionPane;
public class EXERC1 {
    public static void main (String Args[]){
        int vetor[]= new int[50];
        int opc = 0;
        
        while(opc != 9){
            opc = Integer.parseInt(JOptionPane.showInputDialog("1 - Carregar vetor \n2 - Média de Valores entre 10 e 200 \n3 - Soma dos números impares \n9 - Finalizar programa"));
                    switch (opc){
                        case 1:
                            vetor = carregavetor(vetor);
                            break;
                        case 2:
//                            mediavalores(vetor);
                            break;
                        case 3:
//                            somavaloresimpares(vetor);
                            break;
                        case 9:
                            JOptionPane.showMessageDialog(null,"Fim do programa");
                            System.exit(0);
                            break;
                        default: JOptionPane.showMessageDialog(null,"Opção Inválida");}}}
                    
    
    public static int[] carregavetor(int vt[])
        {
        int i;
        for (i = 0; i < 50; i++){
            vt[i]=Integer.parseInt(JOptionPane.showInputDialog("Digite um valor inteiro"));
                    }
        return vt;
        }
    
    public static mediavalores(vetor)
        {
        double soma = 0;
        i = 0;
        for (i = 0, i < 50; i++){
            if{
                vetor[i]
            }
        }
        
        }
}