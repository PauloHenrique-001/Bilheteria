public sealed class Ingresso permits Meia, Familia {

    private String nomeFilme;
    private boolean dublado;
    private double valor;

    public Ingresso(String nomeFilme, boolean dublado, double valor) {
        this.nomeFilme = nomeFilme;
        this.dublado = dublado;
        this.valor = valor;
    }

    public String getNomeFilme() {
        return nomeFilme;
    }

    public void setNomeFilme(String nomeFilme) {
        this.nomeFilme = nomeFilme;
    }

    public boolean isDublado() {
        return dublado;
    }

    public void setDublado(boolean dublado) {
        this.dublado = dublado;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return "----------- Inteira -----------"+
                "\nNome filme: "+getNomeFilme()+
                "\nDub/Leg: "+(isDublado() ? "dublado" : "legendado")+
                "\nValor: "+ getValor();
    }

}
