
import java.util.ArrayList;

public class Estoque {
    private ArrayList<Camiseta> estoqueCamisetas;
    private ArrayList<Calca> estoqueCalca;
    
    public Estoque(){
        this.estoqueCalca = new ArrayList<Calca>();
        this.estoqueCamisetas = new ArrayList<Camiseta>();
    }
    
    //METODO PARA ADD CAMISETA
    public void adicionarCamiseta(Camiseta camiseta){
        estoqueCamisetas.add(camiseta);
        System.out.println("Camiseta "+camiseta.getNome()+" adicionada ao estoque.");
    }
    
    //METODO PARA BUSCAR CAMISETA POR NOME 
    public Camiseta buscarCamisetaPorNome(String nome){
        for(Camiseta c: estoqueCamisetas){
            if(c.getNome().equalsIgnoreCase(nome)){
                return c;
            }
        }return null;
    }
    
    //METODO PARA CONSULTAR ESTOQUE CAMISETAS
    public void consultarEstoqueCamisetas(){
        System.out.println("-------- Estoque de Camisetas --------");
        if(estoqueCamisetas.isEmpty()){
            System.out.println("Nenhuma camiseta em estoque");
        }else{
            for(Camiseta c: estoqueCamisetas){
                System.out.println(c.exibirDetalhes());
            }
        }
    }
    
    //METODO PARA REPOR ESTOQUE CAMISETA
    public void reporCamiseta(String nome, int quantidade){
        Camiseta c = buscarCamisetaPorNome(nome);
        if(c!=null){//se camiseta for diferente de nulo vai repor o estoque
            c.reporEstoque(quantidade);
        }else{
            System.out.println("Camiseta nao encontrada no estoque.");
        }
    }
    
    //METODOS PARA CALCA
    public void adicionarCalca(Calca calca){
        estoqueCalca.add(calca);
        System.out.println("Calca "+calca.getNome()+" adicionada ao estoque.");
    }
    
    public Calca buscarCalcaPorNome(String nome){
        for(Calca c: estoqueCalca){
            if(c.getNome().equalsIgnoreCase(nome)){
                return c;
            }
        }return null;
    }
    
    public void consultarEstoqueCalcas(){
        System.out.println("-------- Estoque de Calca --------");
        if(estoqueCalca.isEmpty()){
            System.out.println("Nenhuma calca em estoque");
        }else{
            for(Calca c: estoqueCalca){
                System.out.println(c.exibirDetalhes());
            }
        }
    }
    
     public void reporCalca(String nome, int quantidade){
        Calca c = buscarCalcaPorNome(nome);
        if(c!=null){//se calca for diferente de nulo vai repor o estoque
            c.reporEstoque(quantidade);
        }else{
            System.out.println("Calca nao encontrada no estoque.");
        }
    }
}
