public class Endereco {
    //ATRIBUTOS
    private String rua;
    private String numero;
    private String bairro;
    private String cidade;
    private String estado;
    private String cep;
    
    //COSNTRUTOR
    public Endereco(String rua, String numero, String bairro, String cidade, String estado, String cep){
        this.rua = rua;
        this.bairro = bairro;
        this.cep = cep;
        this.estado = estado;
        this.numero = numero;
        this.cidade = cidade;
    }
    //GETTER
    public String getRua(){return rua;}
    public String getNumero(){return numero;}
    public String getBairro(){return bairro;}
    public String getCidade(){return cidade;}
    public String getEstado(){return estado;}
    public String getCep(){return cep;}
    
    //SETTER
    public void setRua(String rua){this.rua = rua;}
    public void setNumero(String numero){this.numero = numero;}
    public void setBairro(String bairro){this.bairro = bairro;}
    public void setCidade(String cidade){this.cidade = cidade;}
    public void setEstado(String estado){this.estado = estado;}
    public void setCep(String cep){this.cep = cep;}
    
    //EXIBIR INFORMACAO
    public String exibirDetalhes(){
        return "Rua: "+rua+", no: "+numero+", Bairro: "+bairro+", Cidade: "+cidade+", Estado: "+estado+", CEP: "+cep;
    }
}
