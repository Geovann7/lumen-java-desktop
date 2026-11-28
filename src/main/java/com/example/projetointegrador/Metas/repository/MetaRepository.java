package com.example.projetointegrador.Metas.repository;

import com.example.projetointegrador.Metas.model.Meta;

import java.io.*;
import java.util.ArrayList;

public class MetaRepository {

    private final String ARQUIVO = "metas.dat";

    public void salvar(ArrayList<Meta> metas) {
        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream(ARQUIVO))) {

            out.writeObject(metas);

        } catch (Exception e) {
            System.out.println("Erro ao salvar metas.");
        }
    }

    @SuppressWarnings("unchecked")
    public ArrayList<Meta> carregar() {
        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream(ARQUIVO))) {

            return (ArrayList<Meta>) in.readObject();

        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}