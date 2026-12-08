package controller.model;

/**
 * Classe responsável por colocar a informação no JComboBox
 * @author RodolfoFonseca
 */
public class SorteioCbx {
    private int edicao;

    public SorteioCbx() {
    }

    public SorteioCbx(int edicao) {
        this.edicao = edicao;
    }

    public int getEdicao() {
        return edicao;
    }

    public void setEdicao(int edicao) {
        this.edicao = edicao;
    }

    @Override
    public String toString() {
        return String.valueOf(edicao);
    }
}
