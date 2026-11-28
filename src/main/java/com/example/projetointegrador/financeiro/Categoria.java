package com.example.projetointegrador.financeiro;
import java.io.*;
import java.util.ArrayList;

public class Categoria implements Serializable{
    private String categoriaFinanceira;
    private String descricaoCategoria;
    private String dataCategoria;

    public Categoria(String categoriaFinanceira,String descricaoCategoria,String dataCategoria){
        this.categoriaFinanceira=categoriaFinanceira;
        this.descricaoCategoria=descricaoCategoria;
        this.dataCategoria =dataCategoria;
    }
//GETTER E SETTERS --------------------------------------------------------------------------------------
    public String getCategoriaFinanceira(){
        return categoriaFinanceira;
    }

    public void setCategoriaFinanceira(String categoriaFinanceira){
        this.categoriaFinanceira=categoriaFinanceira;
    }

//---------------
    public String getDescricaoCategoria(){
        return descricaoCategoria;
    }

    public void setDescricaoCategoria(String descricaoCategoria){
        this.descricaoCategoria=descricaoCategoria;
    }
//------------
    public String getDataCategoria(){
        return dataCategoria;
    }

    public void setDataCategoria(String dataCategoria){
        this.dataCategoria=dataCategoria;
    }


    //Será mostrado no ListView
    @Override
    public String toString(){
        return categoriaFinanceira + "/" + descricaoCategoria + "/" + dataCategoria;
    }

//Persistencia
    private static final String CAMINHO_ARQUIVO ="categorias.dat";

    public static void salvarLista(ArrayList<Categoria> categorias) {
        try {
            File arq = new File(CAMINHO_ARQUIVO);
            if (!arq.exists()) {
                arq.createNewFile();
            }
            ObjectOutputStream oss = new ObjectOutputStream(new FileOutputStream(arq));
            oss.writeObject(categorias);
            oss.close();
            System.out.println("Lista salva com sucesso");
        } catch (FileNotFoundException e) {
            System.err.println("Erro ao salvar lista" + e.getMessage());
        } catch (IOException e) {
            System.err.println("Erro ao salvar lista" + e.getMessage());
        }

    }

    public static ArrayList<Categoria> lerLista() {
        ArrayList<Categoria> lista = new ArrayList<>();

        try {
            File arq = new File(CAMINHO_ARQUIVO);

            if (arq.exists()) {
                ObjectInputStream ois =
                        new ObjectInputStream(
                                new FileInputStream(CAMINHO_ARQUIVO));

                lista = (ArrayList<Categoria>) ois.readObject();
                ois.close();
            }

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao ler lista: " + e.getMessage());
        }

        return lista;
    }

    public static void adicionarCategoria(Categoria novaCategoria) {
        ArrayList<Categoria> categorias = lerLista();
        categorias.add(novaCategoria);
        salvarLista(categorias);
    }




















}
