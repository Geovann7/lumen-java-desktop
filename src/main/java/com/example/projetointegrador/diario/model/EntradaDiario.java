package com.example.projetointegrador.diario.model;

import java.time.LocalDate;
import java.io.Serializable;

public class EntradaDiario implements Serializable {

private String titulo;
private String texto;
private LocalDate data;
private String categoria;

private static final long serialVersionUID = 1L;

public EntradaDiario() {
}


public String getTitulo() {
    return titulo;
}

public void setTitulo(String titulo) {
    this.titulo = titulo;
}

public String getTexto() {
    return texto;
}

public void setTexto(String texto) {
    this.texto = texto;
}

public LocalDate  getData() {
    return data;
}

public void setData(LocalDate data) {
    this.data = data;
}

public String getCategoria() {
    return categoria;
}

public void setCategoria(String categoria) {
    this.categoria = categoria;
}

@Override
public String toString() {
    return "EntradaDiario{" + "Título='" + titulo + '\'' + ", Texto='" + texto + '\'' + ",Data='" + data + '\'' + ",categoria='" + categoria + '\'' + '}';
}

public EntradaDiario(String titulo, String texto, LocalDate data, String categoria){
    this.titulo = titulo;
    this.texto = texto;
    this.data = data;
    this.categoria = categoria;
}
}


