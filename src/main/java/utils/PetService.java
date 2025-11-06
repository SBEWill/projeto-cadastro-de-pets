package utils;

import model.Endereco;
import model.Pet;
import model.SexoPet;
import model.TipoPet;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PetService {


    private Scanner scanner;

    public PetService(Scanner scanner) {
        this.scanner = scanner;
    }
    // Método para ler as perguntas do arquivo

    private List<String> lerPerguntas() {
        List<String> perguntas = new ArrayList<>();

        try (Scanner leitor = new Scanner(new File("formulario.txt"))) {
            while (leitor.hasNextLine()) {
                String linha = leitor.nextLine().trim();
                if (!linha.isEmpty()) {
                    perguntas.add(linha);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("❌ Erro: Arquivo formulario.txt não encontrado!");
        }

        return perguntas;
    }

    public Pet cadastrarPet() {
        try {
            System.out.println("\n=== CADASTRO DE PET ===\n");

            // Lê as perguntas do arquivo
            List<String> perguntas = lerPerguntas();

            if (perguntas.isEmpty()) {
                System.out.println("❌ Não foi possível ler as perguntas!");
                return null;
            }

            String nome = lerNomeObrigatorio(perguntas.get(0));

            TipoPet tipo = lerTipoPetComLoop(perguntas.get(1));

            SexoPet sexo = lerSexoPetComLoop(perguntas.get(2));


            System.out.println(perguntas.get(3) + "(OPICIONAL)");
            System.out.print("   Rua: ");
            String rua = Validador.preencherSeVazio(scanner.nextLine());

            System.out.print("   Número: ");
            String numero = Validador.preencherSeVazio(scanner.nextLine());

            System.out.print("   Cidade: ");
            String cidade = Validador.preencherSeVazio(scanner.nextLine());

            Endereco endereco = new Endereco(numero, cidade, rua);

            System.out.println("\n" + perguntas.get(4)+ "(OPICIONAL)");
            System.out.print("Resposta: ");
            String idadeStr = scanner.nextLine();
            double idade = Validador.validarIdade(idadeStr);
            if (idade == 0 && !idadeStr.isEmpty()) {
                idade = 0; // Marca como não informado
            }

            System.out.println("\n" + perguntas.get(5)+ "(OPICIONAL)");
            System.out.print("Resposta: ");
            String pesoStr = scanner.nextLine();
            double peso = Validador.validarPeso(pesoStr);

            System.out.println("\n" + perguntas.get(6)+ "(OPICIONAL)");
            System.out.print("Resposta: ");
            String raca = Validador.preencherSeVazio(scanner.nextLine());
            Validador.validarRaca(raca);

            Pet pet = new Pet(nome, sexo, tipo, endereco, idade, peso, raca);

            boolean salvou = PetArquivoService.salvarPet(pet);

            if (salvou) {
                System.out.println("\n✅ Pet cadastrado e salvo com sucesso!");
            } else {
                System.out.println("\n⚠️ Pet cadastrado, mas houve erro ao salvar o arquivo.");
            }

            return pet;

        } catch (Exception e) {
            System.out.println("\n❌ Erro no cadastro: " + e.getMessage());
            return null;
        }
    }
// metodo auxiliar para loop nome obrigatorio
    private String lerNomeObrigatorio(String pergunta) {
        while (true) {
            try {
                System.out.println("\n" + pergunta + " (OBRIGATÓRIO)");
                System.out.print("Resposta: ");
                String nome = scanner.nextLine();

                Validador.validarNomeCompleto(nome);
                return nome;

            } catch (Exception e) {
                System.out.println(e.getMessage());
                System.out.println("Tente novamente!\n");
            }
        }


    }
    private TipoPet lerTipoPetComLoop(String pergunta) {
        TipoPet tipo = null;

        while (tipo == null) {
            try {
                System.out.println("\n" + pergunta);
                TipoPet.exibirTipo();
                System.out.print("Digite o código: ");
                tipo = TipoPet.escolheTipo(scanner.nextLine());
            } catch (IllegalArgumentException e) {
                System.out.println("❌ " + e.getMessage() + " Tente novamente!\n");
            }
        }

        return tipo;
    }

    private SexoPet lerSexoPetComLoop(String pergunta) {
        SexoPet sexo = null;

        while (sexo == null) {
            try {
                System.out.println("\n" + pergunta);
                SexoPet.exibirSexo();
                System.out.print("Digite o código: ");
                sexo = SexoPet.escolheSexo(scanner.nextLine());
            } catch (IllegalArgumentException e) {
                System.out.println("❌ " + e.getMessage() + " Tente novamente!\n");
            }
        }

        return sexo;
    }


}