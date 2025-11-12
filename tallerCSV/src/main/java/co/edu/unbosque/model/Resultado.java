package co.edu.unbosque.model;

public class Resultado {

    private String algoritmo;
    private String contenidoProcesado;

    public Resultado(String algoritmo, String contenidoProcesado) {
        this.algoritmo = algoritmo;
        this.contenidoProcesado = contenidoProcesado;
    }

    public String getAlgoritmo() {
        return algoritmo;
    }

    public String getContenidoProcesado() {
        return contenidoProcesado;
    }
}
