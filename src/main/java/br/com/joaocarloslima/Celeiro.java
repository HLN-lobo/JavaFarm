package br.com.joaocarloslima;

public class Celeiro {

    private int capacidade = 10;
    private int qtdeBatatas = 1;
    private int qtdeMorangos = 1;
    private int qtdeCenouras = 1;


    public void armazenarBatata() {
        if (getEspacoDisponivel() < 2) {
            throw new RuntimeException("Não ha espaço disponível");
        }
        qtdeBatatas += 2;
    }

    public void armazenarMorango() {
        if (getEspacoDisponivel() < 2) {
            throw new RuntimeException("Não ha espaço disponível");
        }
        qtdeMorangos += 2;
    }

    public void armazenarCenoura() {
        if (getEspacoDisponivel() < 2) {
            throw new RuntimeException("Não ha espaço disponível");
        }
        qtdeCenouras += 2;
    }

    public void consumirBatata() {
        if (qtdeBatatas < 1) {
            throw new RuntimeException("Não há batatas disponíveis");
        }
        qtdeBatatas--;
    }

    public void consumirCenoura() {
        if (qtdeCenouras < 1) {
            throw new RuntimeException("Não há Cenouras disponíveis");
        }
        qtdeCenouras--;
    }

    public void consumirMorango() {
        if (qtdeMorangos < 1) {
            throw new RuntimeException("Não há Morangos disponíveis");
        }
        qtdeMorangos--;
    }

    public int getEspacoDisponivel() {
        return capacidade - (qtdeBatatas + qtdeMorangos + qtdeCenouras);
    }

    public double getOcupacao() {
        double itensTotal = qtdeBatatas + qtdeCenouras + qtdeMorangos;
        return itensTotal / capacidade;
    }

    public boolean celeiroCheio() {
        return getOcupacao() == getEspacoDisponivel();
    }


    public int getCapacidade() {
        return capacidade;
    }

    public int getQtdeBatatas() {
        return qtdeBatatas;
    }

    public int getQtdeMorangos() {
        return qtdeMorangos;
    }

    public int getQtdeCenouras() {
        return qtdeCenouras;
    }
}
