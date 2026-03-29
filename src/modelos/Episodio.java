package modelos;

import calculos.Classificavel;

public class Episodio implements Classificavel {

    private int totalVisualizacoes;

    public int getClassificacao() {
        if (totalVisualizacoes > 100) {
            return 4;
        } else {
            return 2;
        }
    }
    
    public void setTotalVisualizacoes(int totalVisualizacoes) {
        this.totalVisualizacoes = totalVisualizacoes;
    }

    public void setSerie(Serie serie) {
    }

    public void setNumero(int i) {
    }
}

