package poo.poo10;
import Model.Aluno; 
import Model.Funcionario;
import javax.swing.JOptionPane;
public class Poo10 {

    public static void main(String[] args) {
            Aluno aluno1 = new Aluno("107", "Lucas", 18, "31/10", 60.5, 1.80);
            Aluno aluno2 = new Aluno("222", "Fernando", 23, "12/05", 84.3, 1.92);
            
            JOptionPane.showMessageDialog(null, aluno1.getInfo());
            JOptionPane.showMessageDialog(null, aluno2.getInfo());
            
            Funcionario funcionario1 = new Funcionario("José", "987", "Instrutor", 1200.00, "17/09" ,"jose987@gmail.com");
            Funcionario funcionario2 = new Funcionario("Pedro", "555", "Recepcionista", 2.00, "20/08" ,"pedro555@gmail.com");
            
            JOptionPane.showMessageDialog(null, funcionario1.getInfo());
            JOptionPane.showMessageDialog(null, funcionario2.getInfo());
    }

}
