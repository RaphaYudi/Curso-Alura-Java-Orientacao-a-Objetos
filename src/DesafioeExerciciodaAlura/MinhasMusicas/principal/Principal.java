package DesafioeExerciciodaAlura.MinhasMusicas.principal;

import DesafioeExerciciodaAlura.MinhasMusicas.modelo.MinhasPreferidas;
import DesafioeExerciciodaAlura.MinhasMusicas.modelo.Musica;
import DesafioeExerciciodaAlura.MinhasMusicas.modelo.Podcast;

public class Principal {
    public static void main(String[] args) {

        Musica minhamusica = new Musica();
        minhamusica.setTitulo("Sick Love");
        minhamusica.setCantor("RedHotChilliPappers");
        minhamusica.setGenero("Rock");

        for (int i = 0; i < 1000; i++){
            minhamusica.reproduz();
        }

        for (int i = 0; i < 50; i++){
            minhamusica.curte();
        }

        Podcast meuPodcast = new Podcast();
        meuPodcast.setTitulo("BolhaDev");
        meuPodcast.setApresentador("João Alvez");

        for (int i = 0; i < 5000; i++){
            meuPodcast.reproduz();
        }

        for (int i = 0; i < 1000; i++){
            meuPodcast.curte();
        }

        MinhasPreferidas preferidas = new MinhasPreferidas();
        preferidas.inclui(meuPodcast);
        preferidas.inclui(minhamusica);
    }
}
