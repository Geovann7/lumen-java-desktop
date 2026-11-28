package com.example.projetointegrador.Metas.model;

import java.io.Serializable;

public class Meta implements Serializable {

    private static final long serialVersionUID = 1L;

    private String titulo;
    private String descricao;
    private String prazo;
    private int progresso;

    public Meta() {

    }

    public Meta(String titulo, String descricao, String prazo, int progresso) {

        this.titulo = titulo;
        this.descricao = descricao;
        this.prazo = prazo;
        this.progresso = progresso;

    }

    public String getTitulo() {

        return titulo;

    }

    public void setTitulo(String titulo) {

        this.titulo = titulo;

    }

    public String getDescricao() {

        return descricao;

    }

    public void setDescricao(String descricao) {

        this.descricao = descricao;

    }

    public String getPrazo() {

        return prazo;

    }

    public void setPrazo(String prazo) {

        this.prazo = prazo;

    }

    public int getProgresso() {

        return progresso;

    }

    public void setProgresso(int progresso) {

        this.progresso = progresso;

    }

    @Override
    public String toString() {

        return titulo;

    }

}