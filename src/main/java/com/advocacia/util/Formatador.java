package com.advocacia.util;

import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;

public class Formatador {

    public static String formatarCpf(String cpf) {
        cpf = cpf.replaceAll("[^0-9]", "");
        if (cpf.length() == 11) {
            return cpf.substring(0,3) + "." + cpf.substring(3,6) + "."
                 + cpf.substring(6,9) + "-" + cpf.substring(9,11);
        }
        return cpf;
    }

    public static String formatarTelefone(String tel) {
        tel = tel.replaceAll("[^0-9]", "");
        if (tel.length() == 11) {
            return "(" + tel.substring(0,2) + ") " + tel.substring(2,7) + "-" + tel.substring(7,11);
        } else if (tel.length() == 10) {
            return "(" + tel.substring(0,2) + ") " + tel.substring(2,6) + "-" + tel.substring(6,10);
        }
        return tel;
    }

    public static void aplicarPlaceholder(JTextField campo, String placeholder) {
        campo.setForeground(Color.GRAY);
        campo.setText(placeholder);
        campo.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent e) {
                if (campo.getText().equals(placeholder)) {
                    campo.setText("");
                    campo.setForeground(Color.BLACK);
                }
            }
            public void focusLost(java.awt.event.FocusEvent e) {
                if (campo.getText().isEmpty()) {
                    campo.setForeground(Color.GRAY);
                    campo.setText(placeholder);
                }
            }
        });
    }

    public static String getValorCampo(JTextField campo, String placeholder) {
        String val = campo.getText().trim();
        return val.equals(placeholder) ? "" : val;
    }
}
