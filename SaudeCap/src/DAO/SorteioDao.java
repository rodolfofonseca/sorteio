package DAO;

import controller.model.SorteioCbx;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import model.EstatisticaNumero;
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
     *
     * @param model
     * @return
     */
    public boolean salvarDados(Sorteio model) {
        String sql = "INSERT INTO sorteio (edicao, numero_sorteio, numero_1, numero_2, numero_3, numero_4, numero_5, numero_6, numero_7, numero_8, numero_9, numero_10, numero_11, numero_12, numero_13, numero_14, numero_15, numero_16, numero_17, numero_18, numero_19, numero_20, numero_21, numero_22, numero_23, numero_24, numero_25, numero_26, numero_27, numero_28, numero_29, numero_30, numero_31, numero_32, numero_33, numero_34, numero_35, numero_36, numero_37, numero_38, numero_39, numero_40, numero_41, numero_42, numero_43, numero_44, numero_45, numero_46, numero_47, numero_48, numero_49, numero_50, numero_51, numero_52, numero_53, numero_54, numero_55, numero_56, numero_57, numero_58, numero_59, numero_60, data_sorteio, quantidade_numeros_sorteados ) VALUES ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? );";

        try (Connection connection = Conexao.conectar(); PreparedStatement stmt = connection.prepareStatement(sql);) {
            stmt.setInt(1, model.getEdicao());
            stmt.setString(2, model.getNumeroSorteio());

            boolean[] numerosSelecionados = model.getNumerosSelecionados();

            for (int i = 1; i <= 60; i++) {
                stmt.setBoolean(i + 2, numerosSelecionados[i]);
            }

            stmt.setTimestamp(63, model.getDataSorteio());
            stmt.setInt(64, model.getQuantidadeNumeroSorteado());
            return stmt.executeUpdate() > 0;
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }

    public List<EstatisticaNumero> buscarEstatisticasDoBanco() {
        List<EstatisticaNumero> lista = new ArrayList<>();

        String sql = "WITH total AS (SELECT COUNT(*) AS qtd_sorteios FROM sorteio) \"\n"
                + "        + \"SELECT t.numero, \"\n"
                + "        + \"COUNT(*) FILTER (WHERE t.sorteado) AS total_sorteado, \"\n"
                + "        + \"(SELECT qtd_sorteios FROM total) AS total_jogos, \"\n"
                + "        + \"COALESCE(ROUND((COUNT(*) FILTER (WHERE t.sorteado) * 100.0) / NULLIF((SELECT qtd_sorteios FROM total), 0), 2), 0) AS percentual "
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

    /**
     * Função responsável por pesqusiar as edições quando ter 4 registros,
     * significando que o cadastro da edição foi concluido
     *
     * @return
     */
    public List<SorteioCbx> listarEdicoesComQuatroRegistros() {
        List<SorteioCbx> listaEdicoes = new ArrayList<>();

        String sql = "SELECT edicao FROM sorteio GROUP BY edicao HAVING COUNT(*) = 4 ORDER BY edicao DESC";

        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                SorteioCbx sorteio = new SorteioCbx();
                sorteio.setEdicao(rs.getInt("edicao"));
                listaEdicoes.add(sorteio);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar edições: " + e.getMessage(), e);
        }

        return listaEdicoes;
    }

    /**
     * Função responsável por pesquisar todos os dados do sorteio.
     * @param model
     * @return 
     */
    public List<Sorteio> pesquisaSorteio(Sorteio model) {
        List<Sorteio> lista = new ArrayList<>();

        String sql = "SELECT * FROM sorteio WHERE edicao = ? AND numero_sorteio = ?;";

        try (Connection connection = Conexao.conectar(); PreparedStatement ps = connection.prepareStatement(sql.toString())) {
            int parametro = 1;
            ps.setInt(parametro++, model.getEdicao());
            ps.setString(parametro++, model.getNumeroSorteio());

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Sorteio item = new Sorteio();
                    boolean[] numerosSelecionados = new boolean[61];

                    item.setCodigoSorteio(rs.getInt("codigo_sorteio"));
                    item.setEdicao(rs.getInt("edicao"));
                    item.setNumeroSorteio(rs.getString("numero_sorteio"));
                    item.setDataCadastro(rs.getTimestamp("data_cadastro"));
                    item.setDataSorteio(rs.getTimestamp("data_sorteio"));
                    
                    for (int i = 1; i <= 60; i++) {
                        if(rs.getBoolean("numero_"+i) == true){
                            numerosSelecionados[i] = true;
                        }else{
                            numerosSelecionados[i] = false;
                        }
                    }
                    
                    item.setNumerosSelecionados(numerosSelecionados);
                    
                    lista.add(item);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            return lista;
        }
    }
}
