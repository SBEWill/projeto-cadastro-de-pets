// Arquivo: ArquivoHelper.java
package utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ArquivoHelper {

    /**
     * Gera o nome do arquivo no formato: 20231101T1234-FLORZINHADASILVA.TXT
     * @param nomeCompleto Nome e sobrenome do pet
     * @return Nome formatado do arquivo
     */
    public static String gerarNomeArquivo(String nomeCompleto) {
        // 1. Formatar data e hora
        LocalDateTime agora = LocalDateTime.now();
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmm");
        String dataHora = agora.format(formatador);

        // 2. Formatar nome (remover espaços, colocar em maiúsculo)
        String nomeSemEspacos = nomeCompleto.replace(" ", "").toUpperCase();

        // 3. Montar nome completo do arquivo
        return dataHora + "-" + nomeSemEspacos + ".txt";
    }

}