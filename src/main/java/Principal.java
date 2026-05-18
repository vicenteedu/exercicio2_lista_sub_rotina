
import javax.swing.JOptionPane;


public class Principal {
    
    static void potencia() {

        resultado = 1;

        for (int i = 1; i <= b; i++) {
            resultado = resultado * a;
        }
    }
    
    static int a;
    static int b;
    static int resultado;

    public static void main(String[] args) {
        
        a = Integer.parseInt(JOptionPane.showInputDialog("Dgiite o valor da base: "));
        b = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor do expoente: "));
        
        potencia();
        
        JOptionPane.showMessageDialog(null, a + " elevado a " + b + " = " + resultado );

    }
}
