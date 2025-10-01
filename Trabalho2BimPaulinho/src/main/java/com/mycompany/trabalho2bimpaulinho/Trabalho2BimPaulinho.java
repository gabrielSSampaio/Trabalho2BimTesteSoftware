package com.mycompany.trabalho2bimpaulinho;

import javax.swing.SwingUtilities;

public class Trabalho2BimPaulinho {
    public static void main(String[] args) {
        System.out.println("Iniciando o Gerenciador de Tarefas...");
        
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // MUDEI AQUI: Agora chama TelaPrincipal1
                new TelaPrincipal1().setVisible(true);
            }
        });
    }
}