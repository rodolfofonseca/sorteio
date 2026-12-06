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
import model.EstatisticaNumero;

/**
 *
 * @author rodolfo
 */
public class RelatorioRankingImpressao {

    public static void gerarEImprimir(List<EstatisticaNumero> lista) {
        try {
            StringBuilder html = new StringBuilder();
            String dataHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy 'às' HH:mm:ss"));
            int totalJogos = lista.isEmpty() ? 0 : lista.get(0).getTotalJogos();

            html.append("<!DOCTYPE html><html lang='pt-BR'><head><meta charset='UTF-8'>");
            html.append("<title>Relatório de Ranking - Sorteio</title>");
            html.append("<style>");
            html.append("body { font-family: Arial, sans-serif; margin: 20px; color: #222; }");
            html.append("h1 { text-align: center; margin-bottom: 5px; font-size: 22px; }");
            html.append(".subtitulo { text-align: center; color: #555; font-size: 13px; margin-bottom: 20px; }");

            // Grade 6x10 igual à tela
            html.append(".grid-numeros { display: grid; grid-template-columns: repeat(10, 1fr); gap: 8px; max-width: 750px; margin: 0 auto 20px auto; padding: 15px; border: 1px solid #ccc; border-radius: 6px; }");
            html.append(".celula { display: flex; flex-direction: column; align-items: center; justify-content: center; padding: 8px 4px; border-radius: 6px; border: 1px solid rgba(0,0,0,0.15); }");
            html.append(".bolinha { width: 38px; height: 38px; border-radius: 50%; display: flex; align-items: center; justify-content: center; font-weight: bold; font-size: 15px; border: 2px solid #fff; box-shadow: 0 1px 3px rgba(0,0,0,0.2); }");
            html.append(".pct-mini { font-size: 10px; margin-top: 4px; font-weight: bold; }");

            // Cores das faixas
            html.append(".vermelho { background-color: #ffcdd2; } .vermelho .bolinha { background-color: #d32f2f; color: #fff; }");
            html.append(".amarelo  { background-color: #fff9c4; } .amarelo .bolinha  { background-color: #ffc107; color: #212121; border-color: #212121; }");
            html.append(".azul     { background-color: #bbdefb; } .azul .bolinha     { background-color: #1e88e5; color: #fff; }");
            html.append(".verde    { background-color: #c8e6c9; } .verde .bolinha    { background-color: #2e7d32; color: #fff; }");

            // Legenda
            html.append(".legenda { display: flex; justify-content: center; gap: 15px; margin-bottom: 25px; font-size: 12px; }");
            html.append(".legenda span { padding: 4px 10px; border-radius: 4px; border: 1px solid #ccc; }");

            // Tabela
            html.append("table { width: 100%; max-width: 750px; margin: 0 auto; border-collapse: collapse; font-size: 13px; }");
            html.append("th, td { border: 1px solid #ccc; padding: 8px 12px; text-align: left; }");
            html.append("th { background-color: #f0f0f0; }");
            html.append("tr:nth-child(even) { background-color: #fafafa; }");

            // Garante que o navegador imprima as cores de fundo
            html.append("@media print { body { -webkit-print-color-adjust: exact; print-color-adjust: exact; } .no-print { display: none; } }");
            html.append("</style></head><body>");

            html.append("<h1>Relatório Estatístico dos Números Sorteados</h1>");
            html.append("<div class='subtitulo'>Gerado em ").append(dataHora).append(" | Total de jogos analisados: <b>").append(totalJogos).append("</b></div>");

            // 1. Grade visual 6x10
            html.append("<div class='grid-numeros'>");
            for (EstatisticaNumero item : lista) {
                String classeCor = obterClasseCor(item.getPercentual());
                html.append("<div class='celula ").append(classeCor).append("'>")
                        .append("<div class='bolinha'>").append(item.getNumero()).append("</div>")
                        .append("<div class='pct-mini'>").append(String.format(Locale.US, "%.2f%%", item.getPercentual())).append("</div>")
                        .append("</div>");
            }
            html.append("</div>");

            // 2. Legenda
            html.append("<div class='legenda'>")
                    .append("<span class='vermelho'>0% a 25%</span>")
                    .append("<span class='amarelo'>25.01% a 50%</span>")
                    .append("<span class='azul'>50.01% a 75%</span>")
                    .append("<span class='verde'>75.01% a 100%</span>")
                    .append("</div>");

            // 3. Tabela detalhada
            html.append("<table><thead><tr>")
        .append("<th style='width: 60px; text-align:center;'>Pos.</th>")
        .append("<th style='width: 80px; text-align:center;'>Número</th>")
        .append("<th style='width: 80px; text-align:center;'>Saiu</th>")
        .append("<th style='width: 80px; text-align:center;'>Jogos</th>")
        .append("<th style='text-align:center;'>Porcentagem</th>")
        .append("</tr></thead><tbody>");

int posicao = 1;
for (EstatisticaNumero item : lista) {
    String pctFormatado = String.format(Locale.US, "%.2f%%", item.getPercentual());

    html.append("<tr>")
            .append("<td style='text-align:center;'>").append(posicao++).append("º</td>")
            .append("<td style='text-align:center; font-weight:bold;'>").append(item.getNumero()).append("</td>")
            .append("<td style='text-align:center; font-weight:bold;'>").append(item.getQuantidade()).append("</td>")
            .append("<td style='text-align:center; font-weight:bold;'>").append(item.getTotalJogos()).append("</td>")
            .append("<td style='text-align:center; font-weight:bold;'>").append(pctFormatado).append("</td>")
            .append("</tr>");
}

            html.append("</tbody></table>");

            // Abre a caixa de diálogo de impressão automaticamente
            html.append("<script>window.onload = function() { window.print(); };</script>");
            html.append("</body></html>");

            // Salva o arquivo temporário e abre no navegador padrão
            File arquivoHtml = File.createTempFile("relatorio_sorteio_", ".html");
            try (OutputStreamWriter writer = new OutputStreamWriter(new FileOutputStream(arquivoHtml), StandardCharsets.UTF_8)) {
                writer.write(html.toString());
            }

            Desktop.getDesktop().browse(arquivoHtml.toURI());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String obterClasseCor(double pct) {
        if (pct <= 25.0) {
            return "vermelho";
        }
        if (pct <= 50.0) {
            return "amarelo";
        }
        if (pct <= 75.0) {
            return "azul";
        }
        return "verde";
    }
}
