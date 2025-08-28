
import java.util.Scanner;

public class ProjetoExemplo_2B {
    private static  Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        Loja loja = new Loja();
        int opcao;
        
        do{
            exibirMenu();
            opcao = scanner.nextInt();
            scanner.nextLine(); //limpa o buffer do scanner
            
            switch(opcao){
                case 1: cadastrarCliente(loja); break;
                case 2: cadastrarFuncionario(loja); break;
                case 3: cadastrarCamiseta(loja); break;
                case 4: cadastrarCalca(loja); break;
                case 5: realizarVenda(loja); break;
                case 6: loja.consultarEstoqueCamisetas(); break;
                case 7: loja.consultarEstoqueCalcas(); break;
                case 8: reporEstoqueCamiseta(loja); break;
                case 9: reporEstoqueCalca(loja); break;
                case 10: loja.listarClientes();break;
                case 11: loja.listarFuncionarios(); break;
                case 12: loja.listarVendas(); break;
                case 13: System.out.println("Saindo do sistema...");
                
                default: System.out.println("opcao invalida");
            }
            if(opcao!=13){
                System.out.println("pressione enter para continuar...");
                scanner.nextLine();
            }
        }while(opcao!=13);
        scanner.close();
    }
        

        
    private static void exibirMenu(){
        System.out.println("---Menu da loja de roupas---");
        System.out.println("1 - Cadastrar Cliente");
        System.out.println("2 - Cadastrar Funcionario");
        System.out.println("3 - Cadastrar Camiseta no estoque");
        System.out.println("4 - Cadastrar Calca no estoque");
        System.out.println("5 - Realizar venda");
        System.out.println("6 - Consultar estoque de camisetas");
        System.out.println("7 - Consultar estoque de calcas");
        System.out.println("8 - Repor estoque de camiseta");
        System.out.println("9 - Repor estoque de calcas");
        System.out.println("10 - Listar Clientes");
        System.out.println("11 - Listar Funcionarios");
        System.out.println("12 - Listar Vendas");
        System.out.println("13 - Sair");
        System.out.println("Escolha uma opcao: ");
    }
    private static Endereco coletarDadosEndereco(){
        System.out.println("Rua: ");
        String rua = scanner.nextLine();
        System.out.println("Numero: ");
        String numero = scanner.nextLine();
        System.out.println("Bairro: ");
        String bairro = scanner.nextLine();
        System.out.println("Cidade: ");
        String cidade = scanner.nextLine();
        System.out.println("Estado: ");
        String estado = scanner.nextLine();
        System.out.println("CEP: ");
        String cep = scanner.nextLine();
        return new Endereco(rua, numero, bairro, cidade, estado, cep);
    }
    private static void cadastrarCliente(Loja loja){
        System.out.println("----Cadastro do clientes----");
        System.out.println("Nome: ");
        String nome = scanner.nextLine();
        System.out.println("CPF: ");
        String cpf = scanner.nextLine();
        Endereco endereco = coletarDadosEndereco();
        loja.cadastrarCliente(nome, cpf, endereco.getRua(), endereco.getNumero(), endereco.getBairro(), endereco.getCidade(), endereco.getEstado(), endereco.getCep());
    }
    private static void cadastrarFuncionario(Loja loja){
        System.out.println("----Cadastro do funcionario----");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        Endereco endereco = coletarDadosEndereco();
        System.out.print("Cargo: ");
        String cargo = scanner.nextLine();
        System.out.println("Salario: R$");
        double salario = scanner.nextDouble();
        scanner.nextLine();
        loja.cadastrarFuncionario(nome, cpf, endereco.getRua(), endereco.getNumero(), endereco.getBairro(), endereco.getCidade(), endereco.getEstado(), endereco.getCep(), cargo, salario);
    }
    private static void cadastrarCamiseta(Loja loja){
        System.out.println("----Cadastro da roupa----");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.println("Preco: R$");
        double preco = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Tamanho: ");
        String tamanho = scanner.nextLine();
        System.out.println("Estoque: ");
        int quantidadeEstoque = scanner.nextInt();
        scanner.nextLine();
        loja.cadastrarCamiseta(nome, preco, tamanho, quantidadeEstoque);
    }
    private static void cadastrarCalca(Loja loja){
        System.out.println("----Cadastro da calca----");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.println("Preco: R$");
        double preco = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Tamanho: ");
        String tamanho = scanner.nextLine();
        System.out.println("Estoque: ");
        int quantidadeEstoque = scanner.nextInt();
        scanner.nextLine();
        loja.cadastrarCamiseta(nome, preco, tamanho, quantidadeEstoque);
    }
    private static void reporEstoqueCamiseta(Loja loja){
        System.out.println("--Repor estoque de camiseta--");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Quantidade a repor: ");
        int qtd = scanner.nextInt();
        scanner.nextLine();
        loja.reporEstoqueCamiseta(nome, qtd);
    }
    private static void reporEstoqueCalca(Loja loja){
        System.out.println("--Repor estoque de calca--");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Quantidade a repor: ");
        int qtd = scanner.nextInt();
        scanner.nextLine();
        loja.reporEstoqueCamiseta(nome, qtd);
    }
    private static void realizarVenda(Loja loja){
        System.out.println("--Realizar Nova venda--");
        System.out.println("CPF do cliente: ");
        String cpfCliente = scanner.nextLine();
        Cliente cliente = loja.buscarClientePorCpf(cpfCliente);
        if(cliente==null){
            System.out.println("Erro: Cliente com o CPF"+cpfCliente+ " nao encontrado.");
            return;
        }
        
        System.out.println("CPF do funcionario: ");
        String cpfFuncionario = scanner.nextLine();
        Funcionario funcionario = loja.buscarFuncionarioPorCpf(cpfFuncionario);
        if(funcionario==null){
            System.out.println("Erro: Funcionario com o CPF "+cpfFuncionario+ " nao encontrado.");
            return;
        }
        
        Venda venda = new Venda(cliente, funcionario);
        String continuar;
        do{
            System.out.println("Adicionar item na compra (1 - camista, 2 - calca: ");
            int tipoProduto = scanner.nextInt();
            scanner.nextLine();
            if (tipoProduto==1){
                System.out.println("Nome da camiseta: ");
                String nomeCamiseta = scanner.nextLine();
                Camiseta camiseta = loja.buscarCamisetaPorNome(nomeCamiseta);
                if(camiseta!=null){
                    System.out.println("Digitge a quantidade: ");
                    int qtd = scanner.nextInt();
                    scanner.nextLine();
                    venda.adicionarCamiseta(camiseta, qtd);
                }else{
                    System.out.println("Erro: camiseta nao encontrada no estoque.");
                }    
                
            }else if (tipoProduto==2){
                System.out.println("Nome da calca: ");
                String nomeCamiseta = scanner.nextLine();
                Calca calca = loja.buscarCalcaPorNome(nomeCamiseta);
                if(calca!=null){
                    System.out.println("Digitge a quantidade: ");
                    int qtd = scanner.nextInt();
                    scanner.nextLine();
                    venda.adicionarCalca(calca, qtd);
                }else{
                    System.out.println("Erro: calca nao encontrada no estoque.");
                }
            }else{
                System.out.println("opcao de produto invalida.");
            }
            System.out.println("Adicionar outro item na compra? (s/n)");
            continuar = scanner.nextLine();
            }while(continuar.equalsIgnoreCase("s"));
    }
}
