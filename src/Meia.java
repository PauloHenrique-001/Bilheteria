public final class Meia extends Ingresso{

    public Meia(String nomeFilme, boolean dublado, double valor) {
        super(nomeFilme, dublado, valor);
    }

    @Override
    public double getValor() {
        return super.getValor() / 2;
    }

    @Override
    public String toString() {
        return "----------- Meia -----------"+
                "\nNome filme: "+getNomeFilme()+
                "\nDub/Leg: "+(isDublado() ? "dublado" : "legendado")+
                "\nValor: "+ getValor();
    }
}
