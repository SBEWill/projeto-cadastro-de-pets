package will.projetos;

import model.Pet;
import utils.PetService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PetService petService = new PetService(scanner);
        List<Pet> pets = new ArrayList<>();

        while (true){

            System.out.println("1 - Cadastrar um novo pet");
            System.out.println("2 - Alterar os dados do pet cadastrado");
            System.out.println("3 - Deletar um pet cadastrado");
            System.out.println("4 - Listar todos os pets cadastrados");
            System.out.println("5 - Listar pets por algum critério (idade, nome, raça)");
            System.out.println("6 - Sair");
            System.out.print("Escolha uma opção: ");

            try {
                int opc = Integer.parseInt(scanner.nextLine().trim());

                if (opc < 1 || opc > 6) {

                    System.out.println("Opção inválida. Digite um número positivo.");
                    continue;
                }


                if (opc == 6) {

                    System.out.println("Encerrando ...");
                    break;}

                switch (opc){

                    case 1:

                        System.out.println(" Cadastrar um novo pet");
                        Pet novoPet = petService.cadastrarPet();
                        if (novoPet != null) {
                            pets.add(novoPet);}

                        break;

                    case 2:
                        System.out.println("2 - Cadastrar um novo pet");
                        break;

                    case 3:
                        System.out.println("3 - Cadastrar um novo pet");
                        break;

                    case 4:
                        System.out.println("Pets Cadastrados");
                        if (pets.isEmpty()) {
                            System.out.println("\nNenhum pet cadastrado!");
                        } else {
                            System.out.println("\n=== PETS CADASTRADOS ===");
                            for (int i = 0; i < pets.size(); i++) {
                                System.out.println("\n--- Pet " + (i + 1) + " ---");
                                System.out.println(pets.get(i));
                            }
                        }
                        break;

                    case 5:
                        System.out.println("5 - Cadastrar um novo pet");
                        break;

                }



            }catch (NumberFormatException e){

                System.out.println("Digite uma opção válida");
            }

        }
    }
}

