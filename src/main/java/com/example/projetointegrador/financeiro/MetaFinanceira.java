package com.example.projetointegrador.financeiro;

import java.io.*;
import java.util.ArrayList;
import java.io.Serializable;

public class MetaFinanceira implements Serializable {
    private String NomeMeta;
    private double ValorMeta;
    private String DataLimiteMeta;


//Construtor, criando um objeto. Recebe os valores e coloca nos atributos

    public MetaFinanceira(String NomeMeta, double ValorMeta, String DataLimiteMeta) {
        this.NomeMeta = NomeMeta;
        this.ValorMeta = ValorMeta;
        this.DataLimiteMeta = DataLimiteMeta;
    }
//---------------------------------------------------------------------------------------------
//Acessar os atributos com métodos que são GET e SET

    public String getNomeMeta() {
        return NomeMeta;
        // get = devolve o valor a quem pediu, ta lendo
    }

    public void setNomeMeta(String NomeMeta) {
        this.NomeMeta = NomeMeta;
        //set = Recebe um valor novo e salva no atributo
    }


    public double getValorMeta() {
        return ValorMeta;
    }

    public void setValorMeta(double ValorMeta) {
        this.ValorMeta = ValorMeta;
    }


    public String getDataLimiteMeta() {
        return DataLimiteMeta;
    }

    public void setDataLimiteMeta(String DataLimiteMeta) {

        this.DataLimiteMeta = DataLimiteMeta;
    }
//----------------------------------------------------------------------------------------------------


    // Sobreescrevendo override , vai mostrar no ListView
    @Override
    public String toString() {
        return NomeMeta + " / RS" + ValorMeta + "  /   " + DataLimiteMeta;
    }


//Persistencia
//Treinar aqui
    private static final String CAMINHO_ARQUIVO ="ArquivoFinanceiro.dat";

    public static void salvarLista(ArrayList<MetaFinanceira> metas) {
        try {
            File arq = new File(CAMINHO_ARQUIVO);
            if (!arq.exists()) {
                arq.createNewFile();
            }
            ObjectOutputStream oss = new ObjectOutputStream(new FileOutputStream(arq));
            oss.writeObject(metas);
            oss.close();
            System.out.println("Lista salva com sucesso");
        } catch (FileNotFoundException e) {
            System.err.println("Erro ao salvar lista" + e.getMessage());
        } catch (IOException e) {
            System.err.println("Erro ao salvar lista" + e.getMessage());
        }

    }


    public static ArrayList<MetaFinanceira> lerLista() {
        ArrayList<MetaFinanceira> lista = new ArrayList<>();
        try {
            File arq = new File(CAMINHO_ARQUIVO);
            if (arq.exists()) {
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(CAMINHO_ARQUIVO))
                ;
                lista = (ArrayList<MetaFinanceira>) ois.readObject();
                ois.close();
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao ler lista" + e.getMessage());

        }
        return lista; }

        public static void adicionarMeta (MetaFinanceira novaMeta){
            ArrayList<MetaFinanceira> metas = lerLista();
            metas.add(novaMeta);
            salvarLista(metas);
        }
    }

