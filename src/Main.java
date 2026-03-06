public class Main {
    public static void main(String[] args) {

        Carro carro = new Carro("BMW",0,240);

        carro.acelerar(100);
        carro.getVelocidade_atual();
        carro.freiar(120);
    }
}