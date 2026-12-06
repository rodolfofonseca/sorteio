package controller;

import javax.swing.JButton;
import javax.swing.ImageIcon;
import view.JIFCadastroNumeros;
import model.Sorteio;
import DAO.SorteioDao;
import util.Alertas;
/**
 *
 * @author RodolfoFonseca
 */
public class SorteioCtr {
    private Sorteio model;
    private boolean[] numerosSelecionados;
    private SorteioDao dao;

    public SorteioCtr() {
        this.numerosSelecionados = new boolean[61];
        this.model = new Sorteio();
        this.dao = new SorteioDao();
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
        } else {
            botao.setIcon(new ImageIcon(getClass().getResource("/imagens/numeros_sorteio/azul/" + numero + ".png")));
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
     * @param formulario 
     */
    public void colocarFotoFormulario(JIFCadastroNumeros formulario){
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
        
        for(int contador = 0; contador <= 60; contador++){
            numerosSelecionados[contador] = false;
        }
    }
    
    /**
     * Método responsável por cadastrar um novo sorteio no banco de dados
     */
    public void cadastrar(JIFCadastroNumeros formulario){
        this.model.setEdicao(Integer.parseInt(formulario.tbxEdicao.getText().trim()));
        this.model.setNumeroSorteio(String.valueOf(formulario.cbxNumeroSorteio.getSelectedItem()));
        this.model.setNumerosSelecionados(this.numerosSelecionados);
        
        boolean retorno = this.dao.salvarDados(this.model);
        
        if(retorno == true){
            Alertas.sucesso("Sorteio salvo com sucesso!");
            this.colocarFotoFormulario(formulario);
        }else{
            Alertas.erro("Erro ao salvar o sorteio!");
        }
    }
}
