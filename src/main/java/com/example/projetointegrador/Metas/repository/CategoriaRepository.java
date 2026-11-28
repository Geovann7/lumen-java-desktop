package com.example.projetointegrador.Metas.repository;

import com.example.projetointegrador.Metas.model.Categoria;

import java.io.*;
import java.util.ArrayList;

public class CategoriaRepository {

    private final String ARQUIVO = "categoriasRepository.dat";

    public void salvar(ArrayList<Categoria> categorias) {
        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream(ARQUIVO))) {

            out.writeObject(categorias);

        } catch (Exception e) {
            System.out.println("Erro ao salvar categorias.");
        }
    }

    @SuppressWarnings("unchecked")
    public ArrayList<Categoria> carregar() {
        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream(ARQUIVO))) {

            return (ArrayList<Categoria>) in.readObject();

        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}