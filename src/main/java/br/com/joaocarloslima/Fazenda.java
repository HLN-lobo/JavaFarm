package br.com.joaocarloslima;

import java.util.ArrayList;
import java.util.List;

public class Fazenda {

    private List<Terreno> terrenos = new ArrayList<>();
    private Celeiro celeiro = new Celeiro();

    public Fazenda() {
        for (int x = 0; x < 13; x++) {
            for (int y = 0; y < 13; y++) {
                terrenos.add(new Terreno(x, y));
            }
        }
    }

    public void plantarCenoura(int x, int y) {

        if (celeiro.getQtdeCenouras() != 0) {
            Terreno t = getTerreno(x, y);
            if (t.estaOcupado()) {
                throw new RuntimeException("Este terreno já está ocupado!");
            }
            t.plantar(new Cenoura());
            celeiro.consumirCenoura();
        }
    }

    public void plantarBatata(int x, int y) {
        if (celeiro.getQtdeBatatas() != 0) {
            Terreno t = getTerreno(x, y);
            if (t.estaOcupado()) {
                throw new RuntimeException("Este terreno já está ocupado!");
            }
            t.plantar(new Batata());
            celeiro.consumirBatata();
        }
    }

    public void plantarMorango(int x, int y) {
        if (celeiro.getQtdeMorangos() != 0) {
            Terreno t = getTerreno(x, y);
            if (t.estaOcupado()) {
                throw new RuntimeException("Este terreno já está ocupado!");
            }
            t.plantar(new Morango());
            celeiro.consumirMorango();
        }
    }


    public Terreno getTerreno(int x, int y) {
        for (Terreno t : terrenos) {
            if (t.getX() == x && t.getY() == y) {
                return t;
            }
        }
        return null;
    }
    public void colher(int x,int y){
        Terreno t = getTerreno(x, y);
        t.colher(celeiro);
    }

    public Celeiro getCeleiro() {
        return celeiro;
    }
}



