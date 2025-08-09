import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        // Lista de películas por género
        RecomendacionPorGenero rec1 = new RecomendacionPorGenero(
                "Spider-Man",
                "Animación",
                Arrays.asList("Toy Story", "Shrek", "Los Increíbles")
        );

        // Top 10 películas del día
        RecomendacionPopular rec2 = new RecomendacionPopular(
                "Oppenheimer",
                1,
                Arrays.asList("Oppenheimer", "Barbie", "Dune", "Avatar", "John Wick 4",
                        "Super Mario Bros", "Guardianes de la Galaxia 3", "Misión Imposible 7",
                        "Elemental", "Flash")
        );

        // Lista de películas por edad
        RecomendacionPorEdad rec3 = new RecomendacionPorEdad(
                "Frozen",
                7,
                Arrays.asList("Frozen", "Moana", "Encanto")
        );

        Daschboard menu = new Daschboard();
        menu.mostrarElemento(rec1.mostrar());
        menu.mostrarElemento(rec2.mostrar());
        menu.mostrarElemento(rec3.mostrar());
    }
}