package com.example.projetointegrador.Metas.Util;

import java.time.LocalDate;

import java.time.format.DateTimeFormatter;

import java.time.format.DateTimeParseException;

public class DataUtil {

    private static final DateTimeFormatter formatter =

            DateTimeFormatter.ofPattern("dd/MM/yyyy");



    public static boolean validar(String data) {

        try {

            LocalDate.parse(data, formatter);

            return true;

        }

        catch (DateTimeParseException e) {

            return false;

        }

    }



    public static LocalDate converterParaLocalDate(String data) {

        return LocalDate.parse(data, formatter);

    }



    public static String formatar(LocalDate data) {

        return data.format(formatter);

    }

}