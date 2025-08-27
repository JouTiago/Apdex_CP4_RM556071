package br.com.missao;

//Journey Tiago Lopes Ferreira RM556071
public class Apdex {

    public double validarApdex(double satisfatorio, double toleravel, double total) {
        return (satisfatorio + (toleravel / 2)) / total;
    }
}
