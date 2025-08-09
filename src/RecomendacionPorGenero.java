import java.util.List;

public class RecomendacionPorGenero extends Recomendacion {
    String genero;
    List<String> peliculas;

    public RecomendacionPorGenero(String titulo, String genero, List<String> peliculas) {
        super(titulo);
        this.genero = genero;
        this.peliculas = peliculas;
    }

    @Override
    public String mostrar() {
        return "Si te gusta el género " + genero + ", prueba ver: " + titulo +
                "\nOtras recomendaciones: " + peliculas;
    }
}