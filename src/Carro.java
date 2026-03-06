public class Carro {

    private String marca;
    private int velocidade_atual;
    private int velocidade_maxima;

    public Carro(String marca, int velocidade_atual, int getVelocidade_maxima) {
        this.marca = marca;
        this.velocidade_atual = velocidade_atual;
        this.velocidade_maxima = getVelocidade_maxima;
    }

    public Carro() {
        this.velocidade_atual = 0;
    }
    public int getVelocidade_atual() {
        return velocidade_atual;
    }
    public int getVelocidade_maxima() {
        return velocidade_maxima;
    }

    public void acelerar(int valor){

        if (this.velocidade_atual > this.velocidade_maxima){
            this.velocidade_atual -= valor;
            System.out.println("velocidade não pode ultrapassar a velocidade maxima de :" + this.velocidade_maxima + "KM/H");
        }
        if (valor < 0){
            System.out.println("Aceleração não pode ser negativa");
        }else{
            this.velocidade_atual += valor;
            System.out.println("Velocidade atual: " + this.velocidade_atual + "KM/H");
        }
    }

    public void freiar(int valor){
        if (valor > this.velocidade_atual){
            System.out.println("Valor não pode ser maior que a velocidade atual: " + this.velocidade_atual + "KM/H");
        }else{
            this.velocidade_atual -= valor;
            System.out.println("Velocidade atual: " + this.velocidade_atual + "KM/H");
        }
    }


}
