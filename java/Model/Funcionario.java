package Model;
public class Funcionario  {
    
    String nome;
    String id;
    String cargo;
    double salario;
    String dataAdmissao;
    String email;
    
    public Funcionario(){
    }
    
    public Funcionario(String nome, String id, String cargo, double salario, String dataAdmissao, String email) {
        this.nome = nome;
        this.id = id;
        this.cargo = cargo;
        this.salario = salario;
        this.dataAdmissao = dataAdmissao;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getDataAdmissao() {
        return dataAdmissao;
    }

    public void setDataAdmissao(String dataAdmissao) {
        this.dataAdmissao = dataAdmissao;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public String getInfo(){
        return "INFORMAÇÕES: " +
                "\nID: " + id +
                "\nNome: " + nome + 
               "\nCargo: " + cargo + 
               "\nSalário: R$" + salario + 
               "\nData de Admissão: " + dataAdmissao +
                "\nEmail: " + email;
    }

    @Override
    public String toString() {
        return "Funcionario{" + "nome=" + nome + ", id=" + id + ", cargo=" + cargo + ", salario=" + salario + ", dataAdmissao=" + dataAdmissao + ", email=" + email + '}';
    }
    
}
