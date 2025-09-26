package com.example.demo_lista009.dto;

public class CarroResponse {
    private String valor;
    private String mes;

    public CarroResponse(String valor, String mes) {
        this.valor = valor;
        this.mes = mes;
    }

    public String getValor() { return valor; }
    public String getMes() { return mes; }
}
