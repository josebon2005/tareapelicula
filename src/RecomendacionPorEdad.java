import java.util.List;

public class RecomendacionPorEdad extends Recomendacion {
    int edad;
    List<String> peliculas;

    public RecomendacionPorEdad(String titulo, int edad, List<String> peliculas) {
        super(titulo);
        this.edad = edad;
        this.peliculas = peliculas;
    }

    @Override
    public String mostrar() {
        return "Recomendaciones para " + edad + " años: " + titulo +
                "\nOtras recomendaciones: " + peliculas;
    }
}