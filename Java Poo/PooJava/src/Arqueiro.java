public class Arqueiro extends PersonagensRPG {
    public String getArco() {
        return arco;
    }
       public Arqueiro(String arco, String nome, int vida) {
        this.arco = arco;
    }

    public void setArco(String arco) {
        this.arco = arco;
    }

    private String arco;


    
}
