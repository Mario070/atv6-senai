public class Presente {
    String nome;
    int idadeMin;
    int idadeMax;
    String sexo; 

    public Presente(String nome, int idadeMin, int idadeMax, String sexo) {
        this.nome = nome;
        this.idadeMin = idadeMin;
        this.idadeMax = idadeMax;
        this.sexo = sexo;
    }

    public boolean atende(int idade, String sexoCrianca) {
        boolean idadeValida = idade >= idadeMin && idade <= idadeMax;
        boolean sexoValido = sexo.equals("U") || sexo.equals(sexoCrianca);
        return idadeValida && sexoValido;
    }

}
