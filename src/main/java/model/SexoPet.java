package model;

public enum SexoPet {

    MACHO ("M", "Macho"),
    FEMIA ("F", "Fêmia");

    private final String code;
    private final String descricao;

    SexoPet(String code, String descricao) {
        this.code = code;
        this.descricao = descricao;
    }
    public String getCode(){
        return code;
    }

    public String getDescricao(){
        return descricao;
    }

public static SexoPet escolheSexo (String codigo){



        for (SexoPet sexo : SexoPet.values()){

            if (sexo.code.equalsIgnoreCase(codigo)){
              return sexo;
            }


        }
    throw new IllegalArgumentException("Código inválido! Use M ou F");

}

public  static void exibirSexo(){
    System.out.println("Escolha umas das opções: ");
    for (SexoPet sexo : SexoPet.values()){
        System.out.println(sexo.code + " - "+ sexo.descricao);
    }
}


}
