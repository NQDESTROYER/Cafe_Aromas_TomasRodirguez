package org.example.util;

public class EncriptadorPurificador {

    private static final int KEY = 5;

    public static String encriptar(String texto) {
        if (texto == null || texto.isEmpty()) return texto;
        StringBuilder cifrado = new StringBuilder();
        for (int i = 0; i < texto.length(); i++) {
            char encriptado = (char) (texto.charAt(i) + KEY);
            cifrado.append(encriptado);
        }
        return cifrado.toString();
    }

    public static String desencriptar(String textoEncriptado) {
        if (textoEncriptado == null || textoEncriptado.isEmpty()) return textoEncriptado;
        StringBuilder descifrado = new StringBuilder();
        for (int i = 0; i < textoEncriptado.length(); i++) {
            char desencriptado = (char) (textoEncriptado.charAt(i) - KEY);
            // CORREGIDO: usar la variable 'desencriptado'
            descifrado.append(desencriptado);
        }
        return descifrado.toString();
    }
}