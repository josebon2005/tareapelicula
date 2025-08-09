import java.util.List;

public class RecomendacionPopular extends Recomendacion {
    int ranking;
    List<String> topPeliculas;

    public RecomendacionPopular(String titulo, int ranking, List<String> topPeliculas) {
        super(titulo);
        this.ranking = ranking;
        this.topPeliculas = topPeliculas;
    }

    @Override
    public String mostrar() {
        return titulo + " está en el top " + ranking + " de esta semana." +
                "\nTop 10 de hoy: " + topPeliculas;
    }
}