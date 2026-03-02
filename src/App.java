import Diccionario.Diccionario;

public class App {
    public static void main(String[] args) throws Exception {
        Diccionario diccionario = new Diccionario();
      
        String palabra = "";
        while (palabra.toLowerCase() != "salir") {
            palabra = System.console().readLine("Introduzca una palabra y le daré los sinónimos: ");
            String sinonimo = diccionario.sinonimo(palabra);
            if (!sinonimo.equals("") && !sinonimo.equals("null") ) {
                System.out.printf("Sinónimos de %s: %s%n", palabra, sinonimo);
            } else if (sinonimo.equals("")) {
                String respuesta = System.console()
                        .readLine("No conozco sinónimos de esa palabra ¿quiere añadir alguno? (s/n): ").toLowerCase();
                if (respuesta.equals("s")) {
                    diccionario.agregar(
                            System.console().readLine(String.format("Introduzca un sinónimo de %s: ", palabra)),
                            diccionario.ingles(palabra));
                }
            } else {
                String respuesta = System.console()
                        .readLine("No conozco esa palabra ¿quiere añadirla al diccionario? (s/n): ").toLowerCase();
                if (respuesta.equals("s")) {
                    diccionario.agregar(
                            palabra, System.console().readLine(String.format("Introduzca la traducción de %s en inColecciones_glés:", palabra)));
                }
            }

        }
    }
}
