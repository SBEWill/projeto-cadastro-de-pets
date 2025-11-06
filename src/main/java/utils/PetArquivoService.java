package utils;

import model.Pet;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class PetArquivoService {


    private static final String PASTA_PETS = "petsCadastrados";

    /**
     * Salva o Pet em um arquivo .txt
     * @param pet Pet a ser salvo
     * @return true se salvou com sucesso, false se deu erro
     */
    public static boolean salvarPet(Pet pet) {
        try {
            // 1. Criar a pasta se não existir
            File pasta = new File(PASTA_PETS);
            if (!pasta.exists()) {
                pasta.mkdirs(); // Cria a pasta
                System.out.println("📁 Pasta 'petsCadastrados' criada!");
            }

            // 2. Gerar nome do arquivo
            String nomeArquivo = ArquivoHelper.gerarNomeArquivo(pet.getNomeCompleto());
            String caminhoCompleto = PASTA_PETS + File.separator + nomeArquivo;

            // 3. Criar o arquivo e escrever
            try (PrintWriter escritor = new PrintWriter((caminhoCompleto))) {

                // Escreve cada linha (somente respostas!)
                escritor.println("1 - " + pet.getNomeCompleto());
                escritor.println("2 - " + pet.getTipo().getDescricao());
                escritor.println("3 - " + pet.getSexo().getDescricao());
                escritor.println("4 - " + formatarEndereco(pet));
                escritor.println("5 - " + formatarIdade(pet));
                escritor.println("6 - " + formatarPeso(pet));
                escritor.println("7 - " + pet.getRaca());

                System.out.println("✅ Arquivo salvo: " + nomeArquivo);
                return true;
            }

        } catch (IOException e) {
            System.out.println("❌ Erro ao salvar arquivo: " + e.getMessage());
            return false;
        }
    }

    /**
     * Formata o endereço na mesma linha: Rua X, Número Y, Cidade Z
     */
    private static String formatarEndereco(Pet pet) {
        return pet.getEndereco().getRua() + ", " +
                pet.getEndereco().getNumero() + ", " +
                pet.getEndereco().getCidade();
    }

    /**
     * Formata a idade: "6 anos" ou "NÃO INFORMADO"
     */
    private static String formatarIdade(Pet pet) {
        if (pet.getIdade() == 0) {
            return "NÃO INFORMADO";
        }
        return pet.getIdade() + " anos";
    }

    /**
     * Formata o peso: "5kg" ou "NÃO INFORMADO"
     */
    private static String formatarPeso(Pet pet) {
        if (pet.getPeso() == 0) {
            return "NÃO INFORMADO";
        }
        return pet.getPeso() + "kg";
    }
}
