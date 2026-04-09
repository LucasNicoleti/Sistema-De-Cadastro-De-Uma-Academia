package Model;
public class Aluno {
    
//atributos
private String id;
private String nome;
private int idade;
private String datanasc;
private Double  peso;
private Double altura;        
            
//construtor vazio, adiciona os itens depois de criar
public Aluno(){
}
 
//construtor com atributos, atribui os valores ja na sua criação
public Aluno(String id, String nome, int idade, String datanasc, Double peso, Double altura){
    this.id = id;
    this.nome = nome;
    this.idade = idade;
    this.datanasc = datanasc;
    this.peso = peso;
    this.altura = altura;
} 

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getDatanasc() {
        return datanasc;
    }

    public void setDatanasc(String datanasc) {
        this.datanasc = datanasc;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public Double getAltura() {
        return altura;
    }

    public void setAltura(Double altura) {
        this.altura = altura;
    }

public String getInfo() {
        return "INFORMAÇÕES: " +
                "\nID: " + id +
                "\nNome: " + nome + 
               "\nIdade: " + idade + 
               "\nData de Nascimento: " + datanasc + 
               "\nPeso: " + peso +
                "\nAltura: " + altura;
             }   
}          
