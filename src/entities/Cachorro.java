package entities;

public class Cachorro {
    private String nome;
    private String cor;
    private double altura;
    private double peso;

    public Cachorro (String nome, String cor, double altura, double peso){
        this.nome = nome;
        this.cor = cor;
        this.altura = altura;
        this.peso = peso;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getCor() {
        return cor;
    }
    public void setCor(String cor) {
        this.cor = cor;
    }
    public double getAltura() {
        return altura;
    }
    public void setAltura(double altura) {
        this.altura = altura;
    }
    public double getPeso() {
        return peso;
    }
    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String latir() {
        if (nome.equals("Chumbinho")) {
            return "WOLF, WOLF, WOLF!";
        } else {
            return "AU AU AU";
        }
    }

    public String toString() {
        return "Nome: "
                + nome
                + " Cor: "
                + cor
                + " Altura: "
                + altura
                + " Peso: "
                + peso;         
    }
}


