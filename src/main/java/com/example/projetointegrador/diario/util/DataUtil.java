package com.example.projetointegrador.diario.util;

import javafx.scene.control.DatePicker;
import javafx.util.StringConverter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DataUtil {

    private static final DateTimeFormatter FORMATO_BR = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static String formatar(LocalDate data) {
        if (data == null) {
            return "";
        }

        return data.format(FORMATO_BR);
    }

    public static void configurarDatePicker(DatePicker datePicker) {
        datePicker.setConverter(new StringConverter<LocalDate>() {
            @Override
            public String toString(LocalDate data) {
                if (data == null) {
                    return "";
                }

                return data.format(FORMATO_BR);
            }

            @Override
            public LocalDate fromString(String texto) {
                if (texto == null || texto.trim().isEmpty()) {
                    return null;
                }

                return LocalDate.parse(texto, FORMATO_BR);
            }
        });
    }
}