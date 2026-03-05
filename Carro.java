public class Carro {
    private Motor motor;

    public Carro(String tipoMotor) {
        // O Motor é criado dentro do Carro
        this.motor = new Motor(tipoMotor);
    }

    public void mostraCarro() {
        System.out.println("Carro: Mercedes-AMG G 63");
        motor.mostraMotor();
    }
}