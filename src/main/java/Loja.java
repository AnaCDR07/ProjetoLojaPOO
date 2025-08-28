import java.util.ArrayList;

public class Loja implements ICadastro{
    //atributos
    private ArrayList<Cliente> clientes;
    private ArrayList<Funcionario> funcionarios;
    private ArrayList<Venda> vendas;
    private Estoque estoque; //COMPOSICAO
    
    //construtor
    public Loja(){
        this.clientes = new ArrayList<>();
        this.estoque = new Estoque(); 
        this.funcionarios = new ArrayList<>();
        this.vendas = new ArrayList<>();
    }
    

    @Override
    public void cadastrarCliente(String nome, String cpf, String rua, String numero, String bairro, String cidade, String estado, String cep) {
        //CRIAR O OBJETO ENDERECO
        Endereco endereco = new Endereco(rua, numero, bairro, cidade, estado, cep);
        //CRIAR OBJETO CLIENTE
        Cliente cliente = new Cliente(nome, cpf, endereco);
        //ADICIONAR O CLIENTE NA LISTA DE CLIENTES
        clientes.add(cliente);
        //MENSAGEM
        System.out.println("Cliente "+nome+" cadastrado com sucesso.");
    }

    @Override
    public void cadastrarFuncionario(String nome, String cpf, String rua, String numero, String bairro, String cidade, String estado, String cep, String cargo, double salario) {
        Endereco endereco = new Endereco(rua, numero, bairro, cidade, estado, cep);
        Funcionario funcionario = new Funcionario(nome, cpf, endereco, cargo, salario);
        funcionarios.add(funcionario);
        System.out.println("Funcionario "+nome+" cadastrado com sucesso.");
    }

    @Override
    public void cadastrarCamiseta(String nome, double preco, String tamanho, int quantidadeEstoque) {
        Camiseta camiseta = new Camiseta(nome, preco, tamanho, quantidadeEstoque);
        //CHAMAR O METODO ADICIONAR CAMISETA QUE FICA DENTRO DO ESOTQUE
        estoque.adicionarCamiseta(camiseta);
    }

    @Override
    public void cadastrarCalca(String nome, double preco, String tamanho, int quantidadeEstoque) {
        Calca calca = new Calca(nome, preco, tamanho, quantidadeEstoque);
        estoque.adicionarCalca(calca);
    }
    
    //Realiza e venda
    public void realizarVenda(Venda v){
        v.finalizarVenda(); //primeiro finalizamos
        //verificar se a venda é realizada
        if(v.getTotal()>0){
            //adicionar a venda ao historico geral da loja
            this.vendas.add(v);
            //conectamos a venda ao cliente
            Cliente clienteDaVenda = v.getCliente();//obtem o cliente da venda/compra
            if(clienteDaVenda!=null){
                clienteDaVenda.adicionarCompras(v);//adicionado a venda ao historico do cliente
            }
            System.out.println("Venda registrada com sucesso no historico da loja e do cliente.");
            System.out.println(v.exibirDetalhes());
        }
    }
    
    //METODO PARA LISTAR CLIENTES
    public void listarClientes(){
        System.out.println("------Lista de clientes------");
        if(clientes.isEmpty()){
            System.out.println("Nenhum cliente cadastrado.");
        }else{
            for(Cliente c: clientes){
                System.out.println(c.exibirDetalhes());
            }
        }
    }
    //FUNCIONARIO
    public void listarFuncionarios(){
        System.out.println("-------Lista de funcionarios-------");
        if(funcionarios.isEmpty()){
            System.out.println("Nenhum funcionario cadastrado");
        }else{
            for(Funcionario f : funcionarios){
                System.out.println(f.exibirDetalhes());
            }
        }
    }
    //VENDAS
    public void listarVendas(){
        System.out.println("--------Historico de vendas da loja-------");
        if(vendas.isEmpty()){
            System.out.println("Nenhuma venda realizada.");
        }else{
            for(Venda v : vendas){
                System.out.println(v.exibirDetalhes());
            }
        }
    }
    //BUSCAR CLIENTE POR CPF
    public Cliente buscarClientePorCpf(String cpf){
        for(Cliente c : clientes){
            if(c.getCpf().equals(cpf)){
                return c;
            }
        }
        return null;
    }
    //buscar funcionario por cpf
    public Funcionario buscarFuncionarioPorCpf(String cpf){
        for(Funcionario f : funcionarios){
            if(f.getCpf().equals(cpf)){
            return f;
            }
        }
        return null;
    }
    //BUSCAR CAMKSETA POR NOME
    public Camiseta buscarCamisetaPorNome(String nome){
        return estoque.buscarCamisetaPorNome(nome);
    }
    public Calca buscarCalcaPorNome(String nome){
        return estoque.buscarCalcaPorNome(nome);
    }
    public void consultarEstoqueCamisetas(){
        estoque.consultarEstoqueCamisetas();
    }
    public void consultarEstoqueCalcas(){
        estoque.consultarEstoqueCalcas();
    }
    public void reporEstoqueCamiseta(String nome, int quantidade){
        estoque.reporCamiseta(nome, quantidade);
    }
    public void reporEstoqueCalca(String nome, int quantidade){
        estoque.reporCalca(nome, quantidade);
    }
}
