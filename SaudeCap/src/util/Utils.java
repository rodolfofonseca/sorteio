package util;

import java.sql.Timestamp;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;

/**
 * Classe que contém diversos métodos prontos que serão utilizados durante todo
 * o projeto
 *
 * @author RodolfoFonseca
 */
public class Utils {

    /**
     * Função responsável por converter a data em string para timestamp
     *
     * @param data
     * @return
     */
    public static Timestamp converterData(String data) {
        if (data == null) {
            return null;
        }

        try {
            Instant instant = Instant.parse(data);

            return Timestamp.from(instant);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Função responsável por calcular a difrença de datas entre a data atual e
     * a que foi passada por parâmetro na função.
     *
     * @param dataParaCalcula
     * @return
     */
    public static Timestamp calcularDiferenca(Integer dataParaCalcula) {
        Timestamp novaData = Timestamp.from(Instant.now().plusSeconds(dataParaCalcula));

        return novaData;
    }

    /**
     * Função responsável por retornar a data e hora atual no formato Timestamp
     * compatível com o formato utilizado no banco de dados
     *
     * @return
     */
    public static Timestamp dataHoraAtual() {
        Timestamp dataAtual = Timestamp.from(Instant.now());
        return dataAtual;
    }

    /**
     * Responsável por recever a data em UTC e retornar em timestamp
     *
     * @param data
     * @return
     */
    public static Timestamp converterParaTimestamp(String data) {
        Instant instant = Instant.parse(data);

        ZonedDateTime brasilia = instant.atZone(ZoneId.of("America/Sao_Paulo"));

        return Timestamp.from(brasilia.toInstant());
    }

    /**
     * Responsável por pegar a data e hora em timestamp e converter para o horário de brasília.
     * @param data
     * @return 
     */
    public static String dataHoraBrasilia(Timestamp data) {
        return data.toInstant().atZone(ZoneId.of("America/Sao_Paulo")).format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
    }
}
