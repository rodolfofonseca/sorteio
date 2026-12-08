package controller;
import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import model.EstatisticaNumero;

public class RelatorioRankingImpressao {

    public static void gerarESalvarPdf(List<EstatisticaNumero> lista) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Salvar Relatório em PDF");
        fileChooser.setFileFilter(new FileNameExtensionFilter("Arquivos PDF (*.pdf)", "pdf"));
        fileChooser.setSelectedFile(new File("Relatorio_Ranking_Sorteio.pdf"));

        if (fileChooser.showSaveDialog(null) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File arquivoPdf = fileChooser.getSelectedFile();
        if (!arquivoPdf.getName().toLowerCase().endsWith(".pdf")) {
            arquivoPdf = new File(arquivoPdf.getAbsolutePath() + ".pdf");
        }

        try {
            File arquivoHtml = File.createTempFile("relatorio_sorteio_", ".html");
            try (OutputStreamWriter writer = new OutputStreamWriter(new FileOutputStream(arquivoHtml), StandardCharsets.UTF_8)) {
                writer.write(montarHtml(lista));
            }

            String caminhoNavegador = encontrarNavegadorUbuntu();
            if (caminhoNavegador == null) {
                JOptionPane.showMessageDialog(null, "Google Chrome ou Microsoft Edge não encontrado no sistema.");
                return;
            }

            ProcessBuilder pb = new ProcessBuilder(
                caminhoNavegador,
                "--headless",
                "--disable-gpu",
                "--no-pdf-header-footer",
                "--print-to-pdf=" + arquivoPdf.getAbsolutePath(),
                arquivoHtml.toURI().toString()
            );

            Process processo = pb.start();
            processo.waitFor(); // Aguarda terminar de gerar o PDF

            if (arquivoPdf.exists() && Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(arquivoPdf);
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao gerar PDF: " + e.getMessage());
        }
    }

    private static String encontrarNavegadorWindows() {
        String[] caminhos = {
            "C:\\Program Files (x86)\\Microsoft\\Edge\\Application\\msedge.exe",
            "C:\\Program Files\\Microsoft\\Edge\\Application\\msedge.exe",
            "C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe",
            "C:\\Program Files (x86)\\Google\\Chrome\\Application\\chrome.exe"
        };
        for (String caminho : caminhos) {
            if (new File(caminho).exists()) {
                return caminho;
            }
        }
        return null;
    }

    private static String montarHtml(List<EstatisticaNumero> lista) {
        StringBuilder html = new StringBuilder();
        String dataHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy 'às' HH:mm:ss"));
        int totalJogos = lista.isEmpty() ? 0 : lista.get(0).getTotalJogos();

        html.append("<!DOCTYPE html><html lang='pt-BR'><head><meta charset='UTF-8'>");
        html.append("<style>");
        html.append("body { font-family: Arial, sans-serif; margin: 20px; color: #222; -webkit-print-color-adjust: exact; print-color-adjust: exact; }");
        html.append("h1 { text-align: center; margin-bottom: 5px; font-size: 22px; }");
        html.append(".subtitulo { text-align: center; color: #555; font-size: 13px; margin-bottom: 20px; }");
        html.append(".grid-numeros { display: grid; grid-template-columns: repeat(10, 1fr); gap: 8px; max-width: 750px; margin: 0 auto 20px auto; padding: 15px; border: 1px solid #ccc; border-radius: 6px; }");
        html.append(".celula { display: flex; flex-direction: column; align-items: center; justify-content: center; padding: 8px 4px; border-radius: 6px; border: 1px solid rgba(0,0,0,0.15); }");
        html.append(".bolinha { width: 38px; height: 38px; border-radius: 50%; display: flex; align-items: center; justify-content: center; font-weight: bold; font-size: 15px; border: 2px solid #fff; box-shadow: 0 1px 3px rgba(0,0,0,0.2); }");
        html.append(".pct-mini { font-size: 10px; margin-top: 4px; font-weight: bold; }");
        html.append(".vermelho { background-color: #ffcdd2; } .vermelho .bolinha { background-color: #d32f2f; color: #fff; }");
        html.append(".amarelo  { background-color: #fff9c4; } .amarelo .bolinha  { background-color: #ffc107; color: #212121; border-color: #212121; }");
        html.append(".azul     { background-color: #bbdefb; } .azul .bolinha     { background-color: #1e88e5; color: #fff; }");
        html.append(".verde    { background-color: #c8e6c9; } .verde .bolinha    { background-color: #2e7d32; color: #fff; }");
        html.append(".legenda { display: flex; justify-content: center; gap: 15px; margin-bottom: 25px; font-size: 12px; }");
        html.append(".legenda span { padding: 4px 10px; border-radius: 4px; border: 1px solid #ccc; }");
        html.append("table { width: 100%; max-width: 750px; margin: 0 auto; border-collapse: collapse; font-size: 13px; }");
        html.append("th, td { border: 1px solid #ccc; padding: 8px 12px; text-align: center; }");
        html.append("th { background-color: #f0f0f0; }");
        html.append("tr:nth-child(even) { background-color: #fafafa; }");
        html.append("</style></head><body>");

        html.append("<h1>Relatório Estatístico dos Números Sorteados</h1>");
        html.append("<div class='subtitulo'>Gerado em ").append(dataHora).append(" | Total de jogos analisados: <b>").append(totalJogos).append("</b></div>");

        html.append("<div class='grid-numeros'>");
        for (EstatisticaNumero item : lista) {
            String classeCor = obterClasseCor(item.getPercentual());
            html.append("<div class='celula ").append(classeCor).append("'>")
                .append("<div class='bolinha'>").append(item.getNumero()).append("</div>")
                .append("<div class='pct-mini'>").append(String.format(Locale.US, "%.2f%%", item.getPercentual())).append("</div>")
                .append("</div>");
        }
        html.append("</div>");

        html.append("<div class='legenda'>")
            .append("<span class='vermelho'>0% a 25%</span>")
            .append("<span class='amarelo'>25.01% a 50%</span>")
            .append("<span class='azul'>50.01% a 75%</span>")
            .append("<span class='verde'>75.01% a 100%</span>")
            .append("</div>");

        html.append("<table><thead><tr>")
            .append("<th style='width: 60px;'>Pos.</th>")
            .append("<th style='width: 80px;'>Número</th>")
            .append("<th style='width: 80px;'>Saiu</th>")
            .append("<th style='width: 80px;'>Jogos</th>")
            .append("<th>Porcentagem</th>")
            .append("</tr></thead><tbody>");

        int posicao = 1;
        for (EstatisticaNumero item : lista) {
            String pctFormatado = String.format(Locale.US, "%.2f%%", item.getPercentual());
            html.append("<tr>")
                .append("<td>").append(posicao++).append("º</td>")
                .append("<td style='font-weight:bold;'>").append(item.getNumero()).append("</td>")
                .append("<td style='font-weight:bold;'>").append(item.getQuantidade()).append("</td>")
                .append("<td style='font-weight:bold;'>").append(item.getTotalJogos()).append("</td>")
                .append("<td style='font-weight:bold;'>").append(pctFormatado).append("</td>")
                .append("</tr>");
        }

        html.append("</tbody></table></body></html>");
        return html.toString();
    }

    private static String obterClasseCor(double pct) {
        if (pct <= 25.0) return "vermelho";
        if (pct <= 50.0) return "amarelo";
        if (pct <= 75.0) return "azul";
        return "verde";
    }
    
    private static String encontrarNavegadorUbuntu() {
        String[] comandos = {
            "google-chrome",
            "chromium",
            "chromium-browser",
            "microsoft-edge",
            "/usr/bin/google-chrome",
            "/snap/bin/chromium"
        };

        for (String cmd : comandos) {
            try {
                Process p = new ProcessBuilder("which", cmd).start();
                if (p.waitFor() == 0) {
                    return cmd;
                }
            } catch (Exception ignored) {
            }
        }
        return null;
    }
}