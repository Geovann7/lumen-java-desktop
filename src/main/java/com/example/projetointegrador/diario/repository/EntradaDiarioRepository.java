package com.example.projetointegrador.diario.repository;

import com.example.projetointegrador.diario.model.EntradaDiario;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class EntradaDiarioRepository {

    private static final String CAMINHO_ARQUIVO = "dados/entradas.dat";

    private static void salvarLista(ArrayList<EntradaDiario> entradas) {
        try {
            File arq = new File(CAMINHO_ARQUIVO);
            File pasta = arq.getParentFile();

            if (pasta != null && !pasta.exists()) {
                pasta.mkdirs();
            }

            if (!arq.exists()) {
                arq.createNewFile();
            }

            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(arq));
            oos.writeObject(entradas);
            oos.close();

            System.out.println("Lista de entradas do diário salva com sucesso!");

        } catch (FileNotFoundException e) {
            System.err.println("Erro ao salvar lista: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Erro ao salvar lista: " + e.getMessage());
        }
    }

    public static ArrayList<EntradaDiario> lerLista() {
        ArrayList<EntradaDiario> lista = new ArrayList<>();

        try {
            File arq = new File(CAMINHO_ARQUIVO);

            if (arq.exists() && arq.length() > 0) {
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(CAMINHO_ARQUIVO));
                lista = (ArrayList<EntradaDiario>) ois.readObject();
                ois.close();
            }

        } catch (ClassNotFoundException | IOException e) {
            System.err.println("Erro ao ler lista: " + e.getMessage());
        }

        return lista;
    }

    public static ArrayList<EntradaDiario> listar() {
        return lerLista();
    }

    public static void adicionarEntrada(EntradaDiario novaEntrada) {
        ArrayList<EntradaDiario> entradas = lerLista();
        entradas.add(novaEntrada);
        salvarLista(entradas);
    }

    public static void atualizarEntrada(int indice, EntradaDiario entradaAtualizada) {
        ArrayList<EntradaDiario> entradas = lerLista();

        if (indice >= 0 && indice < entradas.size()) {
            entradas.set(indice, entradaAtualizada);
            salvarLista(entradas);
        }
    }

    public static void excluirEntrada(int indice) {
        ArrayList<EntradaDiario> entradas = lerLista();

        if (indice >= 0 && indice < entradas.size()) {
            entradas.remove(indice);
            salvarLista(entradas);
        }
    }
}