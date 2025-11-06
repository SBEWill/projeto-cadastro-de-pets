package utils;

public class Validador {

    public static void validarNomeCompleto(String nome) throws Exception {

        if (nome == null || nome.trim().isEmpty() || nome.equals(Constante.NAO_INFORMADO)) {

            throw new Exception("Nome obrigatório!");
        }
        String[] partes = nome.trim().split("\\s+");
        if (partes.length < 2) {
            throw new Exception("Nome completo obrigatório (nome e sobrenome)!");
        }
        if (!nome.matches("^[a-zA-ZÀ-ÿ\\s]+$")) {
            throw new Exception("Nome não pode conter números ou caracteres especiais!");
        }
    }

    public static double validarPeso(String pesoStr) throws Exception {

        if (pesoStr == null || pesoStr.trim().isEmpty()) {
            return 0;
        }

        try {
            // Substitui vírgula por ponto

            String pesoLimpo = pesoStr.replace(",", ".");
            double peso = Double.parseDouble(pesoLimpo);

            if (peso < 0.5) {
                throw new Exception("Peso muito baixo! Mínimo: 0.5kg");
            }
            if (peso > 60) {
                throw new Exception("Peso muito alto! Máximo: 60kg");
            }

            return peso;

        } catch (NumberFormatException e) {
            throw new Exception("Peso inválido! Digite apenas números.");
        }


    }

    public static double validarIdade(String idadeStr) throws Exception {
        if (idadeStr == null || idadeStr.trim().isEmpty()) {
            return 0;
        }

        try {
            String idadeLimpa = idadeStr.replace(",", ".");
            double idade = Double.parseDouble(idadeLimpa);

            // Regra 7: Máximo 20 anos
            if (idade > 20) {
                throw new Exception("Idade muito alta! Máximo: 20 anos");
            }

            // Regra 8: Se menor que 1 ano, converter meses para anos
            // Ex: 6 meses = 0.5 anos
            // (Usuário digita meses, você converte)
            return idade;

        } catch (NumberFormatException e) {
            throw new Exception("Idade inválida! Digite apenas números.");
        }
    }
    public static void validarRaca(String raca) throws Exception {
         if (raca == null || raca.trim().isEmpty() || raca.equals(Constante.NAO_INFORMADO)) {
            return; // Pode ser NÃO_INFORMADO
        }
        if (!raca.matches("^[a-zA-ZÀ-ÿ\\s]+$")) {
            throw new Exception("Raça não pode conter números ou caracteres especiais!");
        }

    }
    public static String preencherSeVazio(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            return Constante.NAO_INFORMADO;
        }
        return valor.trim();
    }


}