package com.example.projetointegrador.diario.repository;

import com.example.projetointegrador.diario.model.RegistroHumor;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class RegistroHumorRepository {

    private static final String CAMINHO_ARQUIVO = "dados/humores.dat";

    private static void salvarLista(ArrayList<RegistroHumor> humores) {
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
            oos.writeObject(humores);
            oos.close();

            System.out.println("Lista de registros de humor salva com sucesso!");

        } catch (FileNotFoundException e) {
            System.err.println("Erro ao salvar lista: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Erro ao salvar lista: " + e.getMessage());
        }
    }

    public static ArrayList<RegistroHumor> lerLista() {
        ArrayList<RegistroHumor> lista = new ArrayList<>();

        try {
            File arq = new File(CAMINHO_ARQUIVO);

            if (arq.exists() && arq.length() > 0) {
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(CAMINHO_ARQUIVO));
                lista = (ArrayList<RegistroHumor>) ois.readObject();
                ois.close();
            }

        } catch (ClassNotFoundException | IOException e) {
            System.err.println("Erro ao ler lista: " + e.getMessage());
        }

        return lista;
    }

    public static ArrayList<RegistroHumor> listar() {
        return lerLista();
    }

    public static void adicionarRegistro(RegistroHumor novoRegistro) {
        ArrayList<RegistroHumor> humores = lerLista();
        humores.add(novoRegistro);
        salvarLista(humores);
    }

    public static void atualizarRegistro(int indice, RegistroHumor registroAtualizado) {
        ArrayList<RegistroHumor> humores = lerLista();

        if (indice >= 0 && indice < humores.size()) {
            humores.set(indice, registroAtualizado);
            salvarLista(humores);
        }
    }

    public static void excluirRegistro(int indice) {
        ArrayList<RegistroHumor> humores = lerLista();

        if (indice >= 0 && indice < humores.size()) {
            humores.remove(indice);
            salvarLista(humores);
        }
    }
}