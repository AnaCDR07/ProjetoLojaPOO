public abstract class Pessoa {
    //ATRIBUTOS
    protected String nome;
    protected String cpf;
    protected Endereco endereco;//COMPOSICAO - PESSOA 'TEM UM' ENDERECO
    
    //CONSTRUTOR
    public Pessoa(String nome, String cpf, Endereco endereco){
        this.cpf = cpf;
        this.endereco = endereco;
        this.nome = nome;
    }
    //GETTER SETTER
    public String getNome(){return nome;}
    public void setNome (String nome){this.nome = nome;}
    public String getCpf(){return cpf;}
    public void setCpf(String cpf){this.cpf = cpf;}
    public Endereco getEndereco(){return endereco;}
    public void setEndereco(Endereco endereco){this.endereco = endereco;}
    
    //EXIBIR DETALHES
    public String exibirDetalhes(){
        return "Nome: "+nome+", CPF: "+cpf+", Endereco: "+endereco.exibirDetalhes();
    }
}
