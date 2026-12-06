package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import model.Sorteio;
import util.Conexao;

/**
 * Classe responsável pela comunicação com a base de dados
 *
 * @author RodolfoFonseca
 */
public class SorteioDao {

    /**
     * Função responsável por cadastrar um novo sorteio no banco de dados
     * @param model
     * @return 
     */
    public boolean salvarDados(Sorteio model) {
        String sql = "INSERT INTO sorteio (edicao, numero_sorteio, numero_1, numero_2, numero_3, numero_4, numero_5, numero_6, numero_7, numero_8, numero_9, numero_10, numero_11, numero_12, numero_13, numero_14, numero_15, numero_16, numero_17, numero_18, numero_19, numero_20, numero_21, numero_22, numero_23, numero_24, numero_25, numero_26, numero_27, numero_28, numero_29, numero_30, numero_31, numero_32, numero_33, numero_34, numero_35, numero_36, numero_37, numero_38, numero_39, numero_40, numero_41, numero_42, numero_43, numero_44, numero_45, numero_46, numero_47, numero_48, numero_49, numero_50, numero_51, numero_52, numero_53, numero_54, numero_55, numero_56, numero_57, numero_58, numero_59, numero_60 ) VALUES ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? );";

        try (Connection connection = Conexao.conectar(); PreparedStatement stmt = connection.prepareStatement(sql);) {
            stmt.setInt(1, model.getEdicao());
            stmt.setString(2, model.getNumeroSorteio());
            
            boolean[] numerosSelecionados = model.getNumerosSelecionados();

            for (int i = 1; i <= 60; i++) {
                stmt.setBoolean(i + 2, numerosSelecionados[i]);
            }
            return stmt.executeUpdate() > 0;
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }
}
