package com.mycompany.trabalho2bimpaulinho;


import com.mycompany.trabalho2bimpaulinho.GerenciadorDeTarefas;
import com.mycompany.trabalho2bimpaulinho.Prioridade;
import com.mycompany.trabalho2bimpaulinho.RepositorioTarefasEmMemoria;
import com.mycompany.trabalho2bimpaulinho.Tarefa;
import com.mycompany.trabalho2bimpaulinho.GerenciadorDeTarefas;



public class TelaPrincipal1 extends javax.swing.JFrame {
    // ==== COLE ESTA LINHA AQUI ====
    private GerenciadorDeTarefas gerenciador;
            
            

    public TelaPrincipal1() {
    initComponents();
    this.gerenciador = new GerenciadorDeTarefas(new RepositorioTarefasEmMemoria());
    atualizarLista();
}
    
    
    


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        JLtitulo = new javax.swing.JLabel();
        TXtitulo = new javax.swing.JTextField();
        JLdescricao = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        JLprioridade = new javax.swing.JLabel();
        CBprioridade = new javax.swing.JComboBox<>();
        BTadicionarTarefa = new javax.swing.JToggleButton();
        BTexcluirTarefa = new javax.swing.JToggleButton();
        BTmarcarComoConcluida = new javax.swing.JToggleButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        TXrequisicoes = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        JLtitulo.setText("titulo:");

        JLdescricao.setText("Descrição:");

        JLprioridade.setText("Prioridade:");

        CBprioridade.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "BAIXA", "MEDIA", "ALTA", " " }));

        BTadicionarTarefa.setText("Adicionar Tarefa");
        BTadicionarTarefa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTadicionarTarefaActionPerformed(evt);
            }
        });

        BTexcluirTarefa.setText("Excluir Tarefa");
        BTexcluirTarefa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTexcluirTarefaActionPerformed(evt);
            }
        });

        BTmarcarComoConcluida.setText("Marcar como concluida");
        BTmarcarComoConcluida.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTmarcarComoConcluidaActionPerformed(evt);
            }
        });

        TXrequisicoes.setColumns(20);
        TXrequisicoes.setRows(5);
        jScrollPane1.setViewportView(TXrequisicoes);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JLtitulo)
                            .addComponent(JLdescricao)
                            .addComponent(JLprioridade))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(TXtitulo)
                            .addComponent(jTextField1)
                            .addComponent(CBprioridade, 0, 247, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addComponent(BTadicionarTarefa)
                        .addGap(18, 18, 18)
                        .addComponent(BTexcluirTarefa)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(BTmarcarComoConcluida)
                        .addGap(0, 47, Short.MAX_VALUE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(JLtitulo))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(TXtitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addComponent(JLdescricao))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(43, 43, 43)
                        .addComponent(JLprioridade))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(CBprioridade, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(34, 34, 34)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BTadicionarTarefa)
                    .addComponent(BTexcluirTarefa)
                    .addComponent(BTmarcarComoConcluida))
                .addContainerGap(10, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BTadicionarTarefaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTadicionarTarefaActionPerformed
        adicionarTarefa();
    }//GEN-LAST:event_BTadicionarTarefaActionPerformed

    private void BTexcluirTarefaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTexcluirTarefaActionPerformed
        excluirTarefa();
    }//GEN-LAST:event_BTexcluirTarefaActionPerformed

    private void BTmarcarComoConcluidaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTmarcarComoConcluidaActionPerformed
        marcarComoConcluida();
    }//GEN-LAST:event_BTmarcarComoConcluidaActionPerformed


    
        // ========== MÉTODOS DA LÓGICA - COLE AQUI ==========
    
    private void adicionarTarefa() {
        try {
            String titulo = TXtitulo.getText();
            String descricao = jTextField1.getText();
            Prioridade prioridade = Prioridade.valueOf(CBprioridade.getSelectedItem().toString());

            gerenciador.adicionarTarefa(titulo, descricao, prioridade);
            
            TXtitulo.setText("");
            jTextField1.setText("");
            CBprioridade.setSelectedIndex(0);
            
            atualizarLista();
            javax.swing.JOptionPane.showMessageDialog(this, "Tarefa adicionada com sucesso!", "Sucesso", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, e.getMessage(), "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    private void excluirTarefa() {
    try {
        // Pega o texto TODO da área de tarefas
        String textoCompleto = TXrequisicoes.getText();
        if (textoCompleto.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Não há tarefas para excluir!", "Aviso", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Pede o ID para o usuário
        String idText = javax.swing.JOptionPane.showInputDialog(this, "Digite o ID da tarefa para excluir:");
        if (idText != null && !idText.trim().isEmpty()) {
            Integer id = Integer.parseInt(idText.trim());
            if (gerenciador.excluirTarefa(id)) {
                atualizarLista();
                javax.swing.JOptionPane.showMessageDialog(this, "Tarefa excluída!", "Sucesso", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Tarefa não encontrada!", "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        }
    } catch (NumberFormatException e) {
        javax.swing.JOptionPane.showMessageDialog(this, "ID inválido! Digite apenas números.", "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage(), "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
    }
}

private void marcarComoConcluida() {
    try {
        // Pega o texto TODO da área de tarefas
        String textoCompleto = TXrequisicoes.getText();
        if (textoCompleto.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Não há tarefas para marcar como concluídas!", "Aviso", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Pede o ID para o usuário
        String idText = javax.swing.JOptionPane.showInputDialog(this, "Digite o ID da tarefa para marcar como concluída:");
        if (idText != null && !idText.trim().isEmpty()) {
            Integer id = Integer.parseInt(idText.trim());
            if (gerenciador.marcarComoConcluida(id)) {
                atualizarLista();
                javax.swing.JOptionPane.showMessageDialog(this, "Tarefa marcada como concluída! Boa!", "Sucesso", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Tarefa não encontrada!", "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        }
    } catch (NumberFormatException e) {
        javax.swing.JOptionPane.showMessageDialog(this, "ID inválido! Digite apenas números.", "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage(), "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
    }
}

    private void atualizarLista() {
        // Vamos mostrar as tarefas no campo TXrequisicoes
        StringBuilder lista = new StringBuilder();
        for (Tarefa tarefa : gerenciador.listarTodasTarefas()) {
            lista.append(tarefa.toString()).append("\n");
        }
        TXrequisicoes.setText(lista.toString());
    }
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(TelaPrincipal1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TelaPrincipal1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TelaPrincipal1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TelaPrincipal1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TelaPrincipal1().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JToggleButton BTadicionarTarefa;
    private javax.swing.JToggleButton BTexcluirTarefa;
    private javax.swing.JToggleButton BTmarcarComoConcluida;
    private javax.swing.JComboBox<String> CBprioridade;
    private javax.swing.JLabel JLdescricao;
    private javax.swing.JLabel JLprioridade;
    private javax.swing.JLabel JLtitulo;
    private javax.swing.JTextArea TXrequisicoes;
    private javax.swing.JTextField TXtitulo;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}
