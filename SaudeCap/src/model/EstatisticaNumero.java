package model;

/**
 * Classe responsável por guardar as estatíticas dos números
 * @author RodolfoFonseca
 */
public class EstatisticaNumero {
    private int numero;
    private int quantidade;
    private double percentual;
    private int totalJogos;
    
    public EstatisticaNumero(int numero, int quantidade, int totalJogos, double percentual) {
        this.numero = numero;
        this.quantidade = quantidade;
        this.totalJogos = totalJogos;
        this.percentual = percentual;
    }

    public int getNumero() { return numero; }
    public int getQuantidade() { return quantidade; }
    public int getTotalJogos() { return totalJogos; }
    public double getPercentual() { return percentual; }
}
