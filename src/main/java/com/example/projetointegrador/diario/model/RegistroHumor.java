package com.example.projetointegrador.diario.model;

import java.io.Serializable;
import java.time.LocalDate;

public class RegistroHumor implements Serializable {

    private LocalDate data;
    private String humor;
    private String observacao;
    private int intensidade;

    private static final long serialVersionUID = 1L;

    public RegistroHumor() {
    }


    public LocalDate  getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getHumor() {
        return humor;
    }

    public void setHumor(String humor) {
        this.humor = humor;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public int getIntensidade() {
        return intensidade;
    }

    public void setIntensidade(int intensidade) { this.intensidade = intensidade; }

    @Override
    public String toString() {
        return "Registro Humor{" + "Data='" + data + '\'' + ", Humor='" + humor + '\'' + ",Observação='" + observacao + '\'' + ",Intensidade='" + intensidade + '\'' + '}';
    }

    public RegistroHumor(LocalDate data, String humor, String observacao, int intensidade){
        this.data = data;
        this.humor = humor;
        this.observacao = observacao;
        this.intensidade = intensidade;
    }
}




