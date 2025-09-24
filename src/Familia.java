public final class Familia extends Ingresso{

    private int quantidadePessoas;

    public Familia(String nomeFilme, boolean dublado, double valor, int quantidadePessoas) {
        super(nomeFilme, dublado, valor);
        this.quantidadePessoas = quantidadePessoas;
    }

    public int getQuantidadePessoas() {
        return quantidadePessoas;
    }

    public void setQuantidadePessoas(int quantidadePessoas) {
        this.quantidadePessoas = quantidadePessoas;
    }

    @Override
    public double getValor() {
        double valor = super.getValor() * quantidadePessoas;
        if(quantidadePessoas > 3)
            valor -= valor*0.05;

        return valor;
    }

    @Override
    public String toString() {
        return "----------- Família -----------"+
                "\nNome filme: "+getNomeFilme()+
                "\nDub/Leg: "+(isDublado() ? "dublado" : "legendado")+
                "\nQuantidade pessoas: "+quantidadePessoas+
                "\nValor: "+ getValor();
    }
}
