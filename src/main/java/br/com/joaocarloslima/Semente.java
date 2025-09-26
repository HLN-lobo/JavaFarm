package br.com.joaocarloslima;

public class Semente {

    private int tamanho;
    private int tempoDeVida;
    private int tempoDeCrescimento;
    private Produtos produto;
    private int tamanhoMax;

    public Semente(int tamanho, int tempoDeVida, int tempoDeCrescimento, Produtos produto, int tamanhoMax) {
        this.tamanho = tamanho;
        this.tempoDeVida = tempoDeVida;
        this.tempoDeCrescimento = tempoDeCrescimento;
        this.produto = produto;
        this.tamanhoMax = tamanhoMax;
    }

    public void crescer() {
        tempoDeVida++;

        if (tempoDeVida % tempoDeCrescimento == 0 && tamanho < tamanhoMax) {
            tamanho++;
        }
    }

    public boolean podeColher() {
        return tamanho == tamanhoMax;
    }

    public String getImagem() {
        return "images/" + produto + tamanho + ".png";
    }

}
