package model;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class MainTesteEtapa1 {
    public static void main(String[] args) throws FileNotFoundException {

        File arquivo = new File("formulario.txt");
        Scanner lerArquivo = new Scanner(arquivo);
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> perguntas = new ArrayList<>();

        while (lerArquivo.hasNextLine()) {
            String linha = lerArquivo.nextLine();
            if (linha!= null && !linha.trim().isEmpty() ){
                perguntas.add(linha);
            }


        }
        System.out.println(perguntas.get(0));
        String nome = scanner.nextLine();
        System.out.println(nome);
    }
}
