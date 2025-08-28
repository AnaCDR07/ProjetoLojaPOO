public class Calca extends Produto{
    //CONSTRTOR
    public Calca(String nome, double preco, String tamanho, int quantidadeEstoque){
        super(nome, preco, tamanho, quantidadeEstoque);
    }
    //Exibir detalhes
    public String exibirDetalhes(){
        return "Calca: "+super.exibirDetalhes();
    }
}
