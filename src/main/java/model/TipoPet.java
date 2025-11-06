package model;

public enum TipoPet {
    GATO("1", "Gato"),
    CACHORRO("2", "Cachorro");

    private final String code;
    private final String descricao;

    TipoPet(String code, String descricao) {
        this.code = code;
        this.descricao = descricao;
    }

    public String getCode(){
        return code;
    }
    public String getDescricao(){
        return descricao;
    }

    public  static TipoPet escolheTipo (String escolha){
        for (TipoPet tipo : TipoPet.values()){// inteira sobre o enum e espera e espera o argumento do metado
            if(tipo.getCode().equalsIgnoreCase(escolha))// retorna o tipo de acordo com o argumento
                return tipo;
        }

        throw new IllegalArgumentException("Código inválido! Use 1 ou 2");// se for diferente do code da uma exceção
    }

    public static void exibirTipo(){
        System.out.println("Escolha umas das opções: ");
        for (TipoPet tipo : TipoPet.values()){// intero sobre o enum e exibe as posições
            System.out.println(tipo.getCode() + " - " + tipo.getDescricao());//printa o code e a descrição
        }


    }


}
