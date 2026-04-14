public class produto {
    String nome;
    double valor;
    String setor;

    public produto(String nome, double valor, String setor) {
        this.nome = nome;
        this.valor = valor;
        this.setor = setor;
    }
    public produto(String nome){
        this.nome = nome;
        this.valor = 10.00;
        this.setor = "molhos";
    }
    public void receba(String nome, double valor, String setor){

    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public double getValor() {
        return valor;
    }
    public void setValor(double valor) {
        this.valor = valor;
    }
    public String getSetor() {
        return setor;
    }
    public void setSetor(String setor) {
        this.setor = setor;
    }


}
