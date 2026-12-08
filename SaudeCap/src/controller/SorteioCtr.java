package controller;

import javax.swing.JButton;
import javax.swing.ImageIcon;
import view.JIFCadastroNumeros;
import model.Sorteio;
import DAO.SorteioDao;
import controller.model.SorteioCbx;
import java.util.List;
import javax.swing.JComboBox;
import util.Alertas;
import util.Utils;
import util.FormatarData;
import view.JIFPesquisaSorteio;
import java.lang.reflect.Field;
import java.net.URL;

/**
 *
 * @author RodolfoFonseca
 */
public class SorteioCtr {

    private Sorteio model;
    private boolean[] numerosSelecionados;
    private SorteioDao dao;
    private int quantidadeNumerosSorteados;
    public java.util.LinkedList<Integer> ultimosNumeros = new java.util.LinkedList<>();

    public SorteioCtr() {
        this.numerosSelecionados = new boolean[61];
        this.model = new Sorteio();
        this.dao = new SorteioDao();
        this.quantidadeNumerosSorteados = 0;
    }

    /**
     * Troca a imagem do botão de acordo com o clique
     *
     * @param botao
     * @param numero
     */
    public void TrocarImagemBotao(JButton botao, int numero) {
        numerosSelecionados[numero] = !numerosSelecionados[numero];

        if (numerosSelecionados[numero]) {
            botao.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/verde/" + numero + ".png")));
            this.quantidadeNumerosSorteados++;
        } else {
            botao.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero + ".png")));
            this.quantidadeNumerosSorteados--;
        }
    }

    /**
     * Função responsável por colocar no botão a quantidade de dezenas sorteadas
     *
     * @param botao
     */
    public void ColocaDezenasSortadas(JButton botao) {
        if (this.quantidadeNumerosSorteados >= 1 && this.quantidadeNumerosSorteados <= 20) {
            botao.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/verde/" + this.quantidadeNumerosSorteados + ".png")));
        } else if (this.quantidadeNumerosSorteados >= 21 && this.quantidadeNumerosSorteados <= 25) {
            botao.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + this.quantidadeNumerosSorteados + ".png")));
        } else if (this.quantidadeNumerosSorteados >= 26 && this.quantidadeNumerosSorteados <= 30) {
            botao.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/amarelo/" + this.quantidadeNumerosSorteados + ".png")));
        } else {
            botao.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/vermelho/" + this.quantidadeNumerosSorteados + ".png")));
        }
    }

    /**
     * Valida qual número foi clicado
     *
     * @param numero
     * @return
     */
    public boolean isNumeroSelecionado(int numero) {
        return numerosSelecionados[numero];
    }

    /**
     * Método repsonsável por colocar as fotos nos botões correspondentes.
     *
     * @param formulario
     */
    public void colocarFotoFormulario(JIFCadastroNumeros formulario) {
        int numero = 1;
        formulario.btn_1.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_2.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_3.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_4.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_5.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_6.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_7.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_8.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_9.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_10.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_11.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_12.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_13.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_14.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_15.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_16.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_17.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_18.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_19.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_20.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_21.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_22.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_23.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_24.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_25.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_26.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_27.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_28.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_29.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_30.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_31.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_32.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_33.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_34.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_35.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_36.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_37.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_38.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_39.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_40.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_41.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_42.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_43.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_44.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_45.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_46.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_47.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_48.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_49.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_50.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_51.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_52.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_53.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_54.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_55.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_56.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_57.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_58.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_59.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_60.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));

        for (int contador = 0; contador <= 60; contador++) {
            numerosSelecionados[contador] = false;
        }
    }

    /**
     * Função responsável por colocar as fotos no formulário de pesquisa
     *
     * @param formulario
     */
    public void colocarFotoFormularioPesquisa(JIFPesquisaSorteio formulario) {
        int numero = 1;
        formulario.btn_1.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_2.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_3.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_4.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_5.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_6.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_7.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_8.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_9.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_10.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_11.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_12.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_13.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_14.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_15.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_16.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_17.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_18.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_19.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_20.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_21.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_22.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_23.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_24.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_25.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_26.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_27.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_28.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_29.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_30.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_31.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_32.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_33.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_34.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_35.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_36.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_37.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_38.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_39.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_40.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_41.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_42.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_43.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_44.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_45.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_46.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_47.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_48.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_49.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_50.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_51.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_52.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_53.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_54.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_55.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_56.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_57.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_58.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_59.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));
        formulario.btn_60.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero++ + ".png")));

        for (int contador = 0; contador <= 60; contador++) {
            numerosSelecionados[contador] = false;
        }
    }

    /**
     * Método responsável por cadastrar um novo sorteio no banco de dados
     */
    public void cadastrar(JIFCadastroNumeros formulario) {
        try {
            if ("".equals(formulario.tbxDataSorteio.getText().trim().toString())) {
                Alertas.aviso("É necessário informar uma data");
                return;
            }

            this.model.setEdicao(Integer.parseInt(formulario.tbxEdicao.getText().trim()));
            this.model.setNumeroSorteio(String.valueOf(formulario.cbxNumeroSorteio.getSelectedItem()));
            this.model.setNumerosSelecionados(this.numerosSelecionados);
            this.model.setDataSorteio(FormatarData.converterParaTimestamp(formulario.tbxDataSorteio.getText().trim().toString()));
            this.model.setQuantidadeNumeroSorteado(this.quantidadeNumerosSorteados);

            boolean retorno = this.dao.salvarDados(this.model);

            if (retorno == true) {
                Alertas.sucesso("Sorteio salvo com sucesso!");
                this.colocarFotoFormulario(formulario);
            } else {
                Alertas.erro("Erro ao salvar o sorteio!");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    /**
     * Função responsável por preenxer o JComboBox com os dados das edições
     * cadastradas
     *
     * @param comboBox
     */
    public void preencherComboEdicoes(JComboBox<SorteioCbx> comboBox) {
        try {
            comboBox.removeAllItems();
            List<SorteioCbx> edicoes = this.dao.listarEdicoesComQuatroRegistros();
            for (SorteioCbx s : edicoes) {
                comboBox.addItem(s);
            }

        } catch (Exception e) {
            Alertas.erro("Erro ao carregar edições no ComboBox: " + e.getMessage());
        }
    }

    /**
     * Função responsável por pesquisar os sorteios
     *
     * @param formulario
     */
    public void pesquisarSorteio(JIFPesquisaSorteio formulario) {
        try {
            String edicaoString = String.valueOf(formulario.cbxEdicao.getSelectedItem());
            model.setEdicao(Integer.parseInt(edicaoString));
            model.setNumeroSorteio(String.valueOf(formulario.cbxNumeroSorteio.getSelectedItem()));

            List<Sorteio> lista = this.dao.pesquisaSorteio(model);
            Sorteio sorteio = lista.get(0);

            for (int i = 1; i <= 60; i++) {
                try {
                    Field campo = formulario.getClass().getDeclaredField("btn_" + i);
                    campo.setAccessible(true);
                    JButton botao = (JButton) campo.get(formulario);

                    if (botao != null) {
                        // Define a pasta da imagem conforme true (verde) ou false (azul)
                        String corPasta = sorteio.isNumeroMarcado(i) ? "verde" : "azul";
                        String caminhoImagem = "/imagens/numeros_sorteio/" + corPasta + "/" + i + ".png";

                        URL urlImagem = getClass().getResource(caminhoImagem);

                        if (urlImagem != null) {
                            botao.setIcon(new ImageIcon(urlImagem));
                        } else {
                            System.err.println("Imagem não encontrada no projeto: " + caminhoImagem);
                        }
                    }

                } catch (NoSuchFieldException | IllegalAccessException e) {
                    System.err.println("Erro ao acessar o botão btn_" + i + ": " + e.getMessage());
                }
            }
        } catch (Exception ex) {
            Alertas.erro(ex.getMessage());
        }
    }

  
}
