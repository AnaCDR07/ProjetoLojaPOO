import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Locale;
public class Venda {
    private Cliente cliente;
    private Funcionario funcionario;
    private ArrayList<Camiseta> camisetas;
    private ArrayList<Calca> calcas;
    private LocalDateTime data;
    private double total;
    
    public Venda(Cliente cliente, Funcionario funcionario){
        this.cliente = cliente;
        this.funcionario = funcionario;
        this.camisetas = new ArrayList<>();
        this.calcas = new ArrayList<>();
        this.data = LocalDateTime.now();
        this.total = 0.0;
    }
    //GETTER PARA TOTAL CLIENTE E FUNCIONARIO
    public double getTotal(){
        return total;
    }
    public Cliente getCliente(){
        return cliente;
    }
    public Funcionario getFuncionario(){
        return funcionario;
    }
    //CRIAR DEPOIS METODO PARA ADICIONAR PRODUTOS
    public void adicionarCamiseta(Camiseta c, int quant){
        if(c.diminuirEstoque(quant)){
            for(int i=0; i<quant;i++){
                this.camisetas.add(c);
            }
            this.total+=c.getPreco()*quant;
            System.out.println(quant+"x "+c.getNome()+"adicionada a venda.");
        }else{
            System.out.println("Erro: nao tem estoque para "+c.getNome()+". Disponivel: "+c.getQuantidadeEstoque());
        }
    }
    //AICIONAR CALCA
    public void adicionarCalca(Calca c, int quant){
        if(c.diminuirEstoque(quant)){
            for(int i=0; i<quant; i++){
                this.calcas.add(c);
            }
            this.total+=c.getPreco()*quant;
            System.out.println(quant+"x "+c.getNome()+"adicionada a venda.");
        }else{
            System.out.println("Erro: nao tem estoque para "+c.getNome()+". Disponivel: "+c.getQuantidadeEstoque());
        }
    }
    
    //CRIAR DEPOIS METODO PARA FINALIZAR A VENDA
    public void finalizarVenda(){
        if(this.total>0){
            System.out.println("Venda finalizada! Total: R$"+String.format("%.2f", total));
        }else{
            System.out.println("Venda cancelada pois nenhum item foi adicionado.");
        }
    }
    
    //EXIBIR DETALHES
    public String exibirDetalhes(){
        //formata a data para o padrao brasileiro
        String dataFormatada = data.format(DateTimeFormatter.ofPattern("dd/mm/yyyy HH:mm:ss"));
        //cabecalho do recibo
        String recibo = "======== RECIBO DE VENDA ========\n";//quebra uma linha
        recibo+="Data: "+dataFormatada+"\n";
        recibo+="Cliente: "+cliente.getNome()+"\n";
        recibo+="Funcionario: "+funcionario.getNome()+"\n";
        recibo+="-----------------------------------\n";
        recibo+="Itens:\n";
        
        //VERIFICAR SE TEM ALGUM ITEM
        if(camisetas.isEmpty()&&calcas.isEmpty()){
            recibo+=" Sem itens na venda.\n";
        }else{
            //ADIICONAR CADA CAMISETA NO RECIBO
            for(Camiseta camiseta : camisetas){
                recibo+=" - Camiseta: "+camiseta.getNome()+" - R$"+String.format("%.2f",camiseta.getPreco())+"\n";
            }
            //ADICIONAR CADA CALCA NO RECIBO
            for(Calca calca : calcas){
                recibo+=" - Calca: "+calca.getNome()+" - R$"+String.format("%.2f",calca.getPreco())+"\n";
            }
        }
        //ADICIONAR O TOTAL NO RODAPE
        recibo+="-----------------------------------\n";
        recibo+="TOTAL: R$"+String.format("%.2f",total)+"\n";
        recibo+="===================================\n";
        
        return recibo;
    }
}
