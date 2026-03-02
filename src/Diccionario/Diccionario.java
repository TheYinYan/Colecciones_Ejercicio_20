package Diccionario;

import java.util.ArrayList;
import java.util.HashMap;

public class Diccionario {
    static HashMap<String, String> diccionario = new HashMap<>(8);

    public Diccionario() {
        diccionario.put("caliente", "hot");
        diccionario.put("rojo", "red");
        diccionario.put("ardiente", "hot");
        diccionario.put("verde", "green");
        diccionario.put("agujetas", "stiff");
        diccionario.put("abrasador", "hot");
        diccionario.put("hierro", "iron");
        diccionario.put("grande", "big");
    }

    public void agregar(String espanol, String ingles) {
        diccionario.put(espanol, ingles);
    }

    public String sinonimo(String palabra) {

        ArrayList<String> sinonimos = new ArrayList<>();

        String sinonimo = "";
        if (diccionario.containsKey(palabra)) {
            for (String key : diccionario.keySet()) {
                if (diccionario.get(palabra).equals(diccionario.get(key)) && !palabra.equals(key)) {
                    sinonimos.add(key);
                }
            }
            for (int i = 0; i < sinonimos.size(); i++) {
                sinonimo += i < sinonimos.size() - 1 ? sinonimos.get(i) + ", " : sinonimos.get(i);
            }
        } else {
            return "null";
        }

        return sinonimo;
    }

    public String ingles(String key) {
        return diccionario.get(key);
    }
}
