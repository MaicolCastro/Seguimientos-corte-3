import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        // Lista de personas
        List<Persona> personas = Arrays.asList(
                new Persona("Juan", 22, "Bogotá"),
                new Persona("María", 17, "Medellín"),
                new Persona("Carlos", 30, "Bogotá"),
                new Persona("Ana", 25, "Cali"),
                new Persona("Luis", 16, "Bogotá")
        );

        // 1️⃣ Consumer -> Mostrar solo nombres
        System.out.println("1️⃣ Nombres:");
        Consumer<Persona> mostrarNombre = p -> System.out.println(p.getNombre());
        personas.forEach(mostrarNombre);

        // 2️⃣ Predicate -> Mayores de edad
        System.out.println("\n2️⃣ Mayores de edad:");
        Predicate<Persona> esMayor = p -> p.getEdad() >= 18;
        personas.stream()
                .filter(esMayor)
                .forEach(p -> System.out.println(p.getNombre() + " (" + p.getEdad() + " años)"));

        // 3️⃣ Function -> Obtener nombres
        System.out.println("\n3️⃣ Lista de nombres:");
        Function<Persona, String> obtenerNombre = Persona::getNombre;
        List<String> nombres = personas.stream()
                .map(obtenerNombre)
                .collect(Collectors.toList());
        nombres.forEach(System.out::println);

        // 4️⃣ BiConsumer -> Nombre y ciudad
        System.out.println("\n4️⃣ Nombre y ciudad:");
        BiConsumer<String, String> mostrarNombreCiudad = (nombre, ciudad) ->
                System.out.println(nombre + " vive en " + ciudad);
        personas.forEach(p -> mostrarNombreCiudad.accept(p.getNombre(), p.getCiudad()));

        // 5️⃣ BiFunction -> Nombre y edad personalizado
        System.out.println("\n5️⃣ Saludo personalizado:");
        BiFunction<String, Integer, String> saludo = (nombre, edad) ->
                "Hola " + nombre + ", tienes " + edad + " años";
        personas.forEach(p -> System.out.println(saludo.apply(p.getNombre(), p.getEdad())));

        // 6️⃣ Supplier -> Persona aleatoria
        System.out.println("\n6️⃣ Persona aleatoria:");
        Supplier<Persona> generarAleatoria = () -> {
            String[] nombresArray = {"Andrés", "Lucía", "Pedro", "Camila", "Sofía"};
            String[] ciudadesArray = {"Bogotá", "Medellín", "Cali", "Barranquilla", "Cartagena"};
            Random rand = new Random();
            return new Persona(
                    nombresArray[rand.nextInt(nombresArray.length)],
                    rand.nextInt(50) + 1,
                    ciudadesArray[rand.nextInt(ciudadesArray.length)]
            );
        };
        Persona aleatoria = generarAleatoria.get();
        System.out.println(aleatoria);

        // 7️⃣ Function -> Nombres en mayúsculas
        System.out.println("\n7️⃣ Nombres en mayúsculas:");
        Function<String, String> aMayusculas = String::toUpperCase;
        nombres.stream()
                .map(aMayusculas)
                .forEach(System.out::println);

        // 8️⃣ Predicate -> Filtrar solo Bogotá
        System.out.println("\n8️⃣ Personas en Bogotá:");
        Predicate<Persona> esDeBogota = p -> p.getCiudad().equalsIgnoreCase("Bogotá");
        personas.stream()
                .filter(esDeBogota)
                .forEach(p -> System.out.println(p.getNombre()));

        // 9️⃣ Function -> Mensaje completo con nombre, edad y ciudad
        System.out.println("\n9️⃣ Mensaje estilo 'Juan (22 años) es de Bogotá':");
        Function<Persona, String> mensajeCompleto = p ->
                p.getNombre() + " (" + p.getEdad() + " años) es de " + p.getCiudad();
        List<String> mensajes = personas.stream()
                .map(mensajeCompleto)
                .collect(Collectors.toList());
        mensajes.forEach(System.out::println);
    }
}
