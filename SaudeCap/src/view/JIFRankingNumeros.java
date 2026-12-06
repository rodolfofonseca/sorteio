package view;

import controller.RelatorioRankingImpressao;
import java.awt.*;
import java.sql.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;
import model.EstatisticaNumero;
import util.Conexao;

/**
 * Formulário que mostra o ranking dos números
 *
 * @author RodolfFonseca
 */
public class JIFRankingNumeros extends JInternalFrame {

    private JPanel painelNumeros;
    private Timer timerAtualizacao;
    private JLabel lblStatus;
    private JButton btnImprimir;
    private ScheduledExecutorService scheduler;
    private List<EstatisticaNumero> ultimaLista = new ArrayList<>();

    public JIFRankingNumeros() {
        super("Ranking dos Números Sorteados", true, true, true, true);
        initComponents();

        iniciarThreadAtualizacao();
    }

    private void initComponents() {
        setSize(820, 510);
        setLayout(new BorderLayout(10, 10));

        painelNumeros = new JPanel(new GridLayout(6, 10, 8, 8));
        painelNumeros.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(),
                "Números",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Tahoma", Font.BOLD, 12)
        ));

        JPanel container = new JPanel(new BorderLayout());
        container.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
        container.add(painelNumeros, BorderLayout.CENTER);

        // Painel inferior com o status na esquerda e o botão Imprimir na direita
        JPanel painelRodape = new JPanel(new BorderLayout());
        painelRodape.setBorder(BorderFactory.createEmptyBorder(0, 10, 8, 10));

        lblStatus = new JLabel("Carregando dados...");

        btnImprimir = new JButton("Imprimir Relatório");
        btnImprimir.addActionListener(e -> {
            if (ultimaLista != null && !ultimaLista.isEmpty()) {
                RelatorioRankingImpressao.gerarEImprimir(ultimaLista);
            } else {
                JOptionPane.showMessageDialog(this, "Aguarde o carregamento dos dados para imprimir.");
            }
        });

        painelRodape.add(lblStatus, BorderLayout.WEST);
        painelRodape.add(btnImprimir, BorderLayout.EAST);

        add(container, BorderLayout.CENTER);
        add(painelRodape, BorderLayout.SOUTH);

        // Encerra a thread quando fechar o JInternalFrame
        addInternalFrameListener(new InternalFrameAdapter() {
            @Override
            public void internalFrameClosed(InternalFrameEvent e) {
                pararThread();
            }
        });
    }

    private void iniciarThreadAtualizacao() {
        scheduler = Executors.newSingleThreadScheduledExecutor();

        // Executa imediatamente (delay 0) e repete a cada 10 segundos
        scheduler.scheduleAtFixedRate(() -> {
            try {
                System.out.println("Buscando ranking no banco... " + LocalTime.now());
                List<EstatisticaNumero> lista = buscarEstatisticasDoBanco();

                // Atualiza a interface gráfica com segurança na Thread do Swing
                SwingUtilities.invokeLater(() -> {
                    renderizarBotoes(lista);
                    String hora = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
                    lblStatus.setText("Última atualização: " + hora + " (atualiza a cada 10s)");
                });

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }, 0, 10, TimeUnit.SECONDS);
    }

    public void pararThread() {
        if (scheduler != null && !scheduler.isShutdown()) {
            scheduler.shutdownNow();
            System.out.println("Thread do ranking encerrada.");
        }
    }

    private void iniciarAtualizacaoAutomatica() {
        System.out.println("ATUALIZOU");
        timerAtualizacao = new Timer(10000, e -> atualizarEmSegundoPlano());
        timerAtualizacao.start();
    }

    public void atualizarEmSegundoPlano() {
        // SwingWorker executa o SELECT fora da thread visual (não trava o sistema)
        SwingWorker<List<EstatisticaNumero>, Void> worker = new SwingWorker<List<EstatisticaNumero>, Void>() {

            @Override
            protected List<EstatisticaNumero> doInBackground() throws Exception {
                // Roda em background: busca no banco sem travar a tela
                return buscarEstatisticasDoBanco();
            }

            @Override
            protected void done() {
                // Roda de volta na thread do Swing assim que o banco responder
                try {
                    List<EstatisticaNumero> lista = get();
                    renderizarBotoes(lista);
                } catch (Exception ex) {
                    System.err.println("Erro na atualização automática do ranking: " + ex.getMessage());
                }
            }
        };

        worker.execute();
    }

    private void renderizarBotoes(List<EstatisticaNumero> lista) {
        this.ultimaLista = lista;
        painelNumeros.removeAll();

        for (EstatisticaNumero item : lista) {
            JButton btn = criarBotaoNumero(item);
            painelNumeros.add(btn);
        }

        painelNumeros.revalidate();
        painelNumeros.repaint();
    }

    private JButton criarBotaoNumero(EstatisticaNumero item) {
        int numero = item.getNumero();
        double pct = item.getPercentual();

        String pastaCor;
        Color corFundo;

        if (pct <= 25.0) {
            pastaCor = "vermelho";
            corFundo = new Color(255, 205, 210);
        } else if (pct <= 50.0) {
            pastaCor = "amarelo";
            corFundo = new Color(255, 249, 196);
        } else if (pct <= 75.0) {
            pastaCor = "azul";
            corFundo = new Color(187, 222, 251);
        } else {
            pastaCor = "verde";
            corFundo = new Color(200, 230, 201);
        }

        JButton btn = new JButton();
        btn.setPreferredSize(new Dimension(65, 60));
        btn.setFocusPainted(false);
        btn.setBackground(corFundo);
        btn.setOpaque(true);

        String caminhoIcone = "/imagens/numeros_sorteio/" + pastaCor + "/" + numero + ".png";
        java.net.URL url = getClass().getResource(caminhoIcone);
        if (url != null) {
            btn.setIcon(new ImageIcon(url));
        } else {
            btn.setText(String.valueOf(numero));
        }

        btn.setToolTipText(String.format(
                "Número %d: saiu %d vez(es) (%.2f%%)",
                numero, item.getQuantidade(), pct
        ));

        return btn;
    }

    private List<EstatisticaNumero> buscarEstatisticasDoBanco() {
        List<EstatisticaNumero> lista = new ArrayList<>();

        String sql = "WITH total AS (SELECT COUNT(*) AS qtd_sorteios FROM sorteio) SELECT t.numero,  COUNT(*) FILTER (WHERE t.sorteado) AS total_sorteado,  (SELECT qtd_sorteios FROM total) AS total_jogos, COALESCE(ROUND((COUNT(*) FILTER (WHERE t.sorteado) * 100.0) / NULLIF((SELECT qtd_sorteios FROM total), 0), 2), 0) AS percentual "
                + "FROM sorteio, "
                + "LATERAL UNNEST("
                + "ARRAY[1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30,31,32,33,34,35,36,37,38,39,40,41,42,43,44,45,46,47,48,49,50,51,52,53,54,55,56,57,58,59,60], "
                + "ARRAY[numero_1,numero_2,numero_3,numero_4,numero_5,numero_6,numero_7,numero_8,numero_9,numero_10,numero_11,numero_12,numero_13,numero_14,numero_15,numero_16,numero_17,numero_18,numero_19,numero_20,numero_21,numero_22,numero_23,numero_24,numero_25,numero_26,numero_27,numero_28,numero_29,numero_30,numero_31,numero_32,numero_33,numero_34,numero_35,numero_36,numero_37,numero_38,numero_39,numero_40,numero_41,numero_42,numero_43,numero_44,numero_45,numero_46,numero_47,numero_48,numero_49,numero_50,numero_51,numero_52,numero_53,numero_54,numero_55,numero_56,numero_57,numero_58,numero_59,numero_60]"
                + ") AS t(numero, sorteado) "
                + "GROUP BY t.numero "
                + "ORDER BY total_sorteado DESC, t.numero ASC";

        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new EstatisticaNumero(
                        rs.getInt("numero"),
                        rs.getInt("total_sorteado"),
                        rs.getInt("total_jogos"),
                        rs.getDouble("percentual")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Erro SQL: " + e.getMessage());
        }

        return lista;
    }
}
