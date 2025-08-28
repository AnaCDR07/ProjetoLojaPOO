public abstract class Produto {
    protected String nome;
    protected double preco;
    protected String tamanho;
    protected int quantidadeEstoque;
    
    public Produto(String nome, double preco, String tamanho, int quantidadeEstoque){
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
        this.tamanho = tamanho;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }
    //DIMINUIR ESTOQUE
    public boolean diminuirEstoque(int quantidade){
        if(quantidade > 0 && quantidade <= this.quantidadeEstoque){
            int novoEstoque = this.quantidadeEstoque - quantidade;
            this.setQuantidadeEstoque(novoEstoque);
            return true;
        }else{
            System.out.println("Quantidade deve ser maior que 0.");
            return false;
        }
    }
    //REPOR ESTOQUE
    public void reporEstoque(int quantidade){
        if(quantidade>0){
            int novoEstoque = this.quantidadeEstoque + quantidade;
            this.setQuantidadeEstoque(novoEstoque);
        }else{
            System.out.println("Erro: a quantidade dev ser maior do que 0.");
        }
    }
    //EXIBIR DETALHES
    public String exibirDetalhes(){
        return "Produto: "+ nome+", Preco: R$"+String.format("%.2f", preco)+", Tamanho: "+tamanho+", Estoque: "+quantidadeEstoque;
    }
}