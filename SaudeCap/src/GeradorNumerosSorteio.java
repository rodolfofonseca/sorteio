import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
/**
 *
 * @author rodolfo
 */
public class GeradorNumerosSorteio {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int tamanho = 50; // Largura e altura em pixels
        //String pastaSaida = "numeros_sorteio";
        //String pastaSaida = "numeros_sorteio_verde_50px";
         String pastaSaida = "numeros_sorteio_amarelo_50px";
        
        // Cria a pasta se não existir
        new File(pastaSaida).mkdirs();

        for (int numero = 1; numero <= 60; numero++) {
            try {
                //FUNDO AZUL
                /*BufferedImage imagem = new BufferedImage(tamanho, tamanho, BufferedImage.TYPE_INT_ARGB);
                Graphics2D g2d = imagem.createGraphics();

                // Melhora a qualidade (suaviza as bordas)
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

                // 1. Desenha o círculo (margem reduzida para 2px)
                int margem = 2;
                int diametro = tamanho - (margem * 2);
                g2d.setColor(new Color(30, 136, 229)); // Azul
                g2d.fillOval(margem, margem, diametro, diametro);

                // 2. Desenha uma borda branca interna (espessura ajustada para 1.5px)
                g2d.setColor(Color.WHITE);
                g2d.setStroke(new BasicStroke(1.5f));
                g2d.drawOval(margem + 2, margem + 2, diametro - 4, diametro - 4);

                // 3. Fonte ajustada para 20pt para caber perfeitamente nos 50px
                g2d.setFont(new Font("Arial", Font.BOLD, 20));
                String texto = String.valueOf(numero);
                
                FontMetrics fm = g2d.getFontMetrics();
                int x = (tamanho - fm.stringWidth(texto)) / 2;
                int y = ((tamanho - fm.getHeight()) / 2) + fm.getAscent();

                // 4. Desenha o número
                g2d.setColor(Color.WHITE);
                g2d.drawString(texto, x, y);

                g2d.dispose();

                // Salva o arquivo (ex: numeros_sorteio_50px/1.png)
                File arquivo = new File(pastaSaida + "/" + numero + ".png");
                ImageIO.write(imagem, "png", arquivo);*/
                
                //FUNDO VERDE
                 /*BufferedImage imagem = new BufferedImage(tamanho, tamanho, BufferedImage.TYPE_INT_ARGB);
                Graphics2D g2d = imagem.createGraphics();

                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

                // 1. Desenha o círculo com fundo VERDE
                int margem = 2;
                int diametro = tamanho - (margem * 2);
                g2d.setColor(new Color(46, 125, 50)); // Verde
                g2d.fillOval(margem, margem, diametro, diametro);

                // 2. Borda branca interna
                g2d.setColor(Color.WHITE);
                g2d.setStroke(new BasicStroke(1.5f));
                g2d.drawOval(margem + 2, margem + 2, diametro - 4, diametro - 4);

                // 3. Fonte e centralização
                g2d.setFont(new Font("Arial", Font.BOLD, 20));
                String texto = String.valueOf(numero);
                
                FontMetrics fm = g2d.getFontMetrics();
                int x = (tamanho - fm.stringWidth(texto)) / 2;
                int y = ((tamanho - fm.getHeight()) / 2) + fm.getAscent();

                // 4. Desenha o número
                g2d.setColor(Color.WHITE);
                g2d.drawString(texto, x, y);

                g2d.dispose();

                // Salva o arquivo (ex: numeros_sorteio_verde_50px/1.png)
                File arquivo = new File(pastaSaida + "/" + numero + ".png");
                ImageIO.write(imagem, "png", arquivo);*/
                 
                 
                 //FUNDO VERMELHO
                 /*BufferedImage imagem = new BufferedImage(tamanho, tamanho, BufferedImage.TYPE_INT_ARGB);
                Graphics2D g2d = imagem.createGraphics();

                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

                // 1. Desenha o círculo com fundo VERMELHO
                int margem = 2;
                int diametro = tamanho - (margem * 2);
                g2d.setColor(new Color(211, 47, 47)); // Vermelho
                g2d.fillOval(margem, margem, diametro, diametro);

                // 2. Borda branca interna
                g2d.setColor(Color.WHITE);
                g2d.setStroke(new BasicStroke(1.5f));
                g2d.drawOval(margem + 2, margem + 2, diametro - 4, diametro - 4);

                // 3. Fonte e centralização
                g2d.setFont(new Font("Arial", Font.BOLD, 20));
                String texto = String.valueOf(numero);
                
                FontMetrics fm = g2d.getFontMetrics();
                int x = (tamanho - fm.stringWidth(texto)) / 2;
                int y = ((tamanho - fm.getHeight()) / 2) + fm.getAscent();

                // 4. Desenha o número
                g2d.setColor(Color.WHITE);
                g2d.drawString(texto, x, y);

                g2d.dispose();

                // Salva o arquivo (ex: numeros_sorteio_vermelho_50px/1.png)
                File arquivo = new File(pastaSaida + "/" + numero + ".png");
                ImageIO.write(imagem, "png", arquivo);*/
                 
                 //FUNDO AMARELO
                  BufferedImage imagem = new BufferedImage(tamanho, tamanho, BufferedImage.TYPE_INT_ARGB);
                Graphics2D g2d = imagem.createGraphics();

                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

                // 1. Desenha o círculo com fundo AMARELO
                int margem = 2;
                int diametro = tamanho - (margem * 2);
                g2d.setColor(new Color(255, 193, 7)); // Amarelo (Âmbar)
                g2d.fillOval(margem, margem, diametro, diametro);

                // 2. Borda interna escura (para dar contraste com o amarelo)
                g2d.setColor(new Color(33, 33, 33));
                g2d.setStroke(new BasicStroke(1.5f));
                g2d.drawOval(margem + 2, margem + 2, diametro - 4, diametro - 4);

                // 3. Fonte e centralização
                g2d.setFont(new Font("Arial", Font.BOLD, 20));
                String texto = String.valueOf(numero);
                
                FontMetrics fm = g2d.getFontMetrics();
                int x = (tamanho - fm.stringWidth(texto)) / 2;
                int y = ((tamanho - fm.getHeight()) / 2) + fm.getAscent();

                // 4. Desenha o número em cinza bem escuro (melhor leitura que branco no amarelo)
                g2d.setColor(new Color(33, 33, 33));
                g2d.drawString(texto, x, y);

                g2d.dispose();

                // Salva o arquivo (ex: numeros_sorteio_amarelo_50px/1.png)
                File arquivo = new File(pastaSaida + "/" + numero + ".png");
                ImageIO.write(imagem, "png", arquivo);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        System.out.println("60 imagens geradas com sucesso na pasta '" + pastaSaida + "'!");
    }
    
}
