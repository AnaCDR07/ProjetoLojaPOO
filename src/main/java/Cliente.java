import java.util.ArrayList;
public class Cliente extends Pessoa{
    //ATRIBUTO ADICIONAL
    private ArrayList<Venda> historicoCompras;
    //CONTRUTOR
    public Cliente(String nome, String cpf, Endereco endereco){
        super(nome,cpf,endereco);
        this.historicoCompras = new ArrayList<Venda>();
    }
    //ADICIONAR COMPRA
    public void adicionarCompras(Venda venda){
        historicoCompras.add(venda);
    }
    //LISTAR COMPRAS
    public void listarCompras(){
        System.out.println("Historico de compras de "+getNome()+":");
        if(historicoCompras.isEmpty()){
            System.out.println("Nenhuma compra registrada.");
        }else{
            for (Venda venda : historicoCompras){
                System.out.println(venda.exibirDetalhes());
            }
        }
    }
    //EXIBIR DETALHES
    public String exibirDetalhes(){
        return super.exibirDetalhes() + ", Numer de compras: "+historicoCompras.size();//historico de memoria||tamanho do vetor
    }
    
}
