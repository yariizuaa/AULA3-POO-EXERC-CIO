public class Motor {
    private String tipo;

    public Motor(String tipo) {
        this.tipo = tipo;
    }

    public void mostraMotor() {
        System.out.println("Motor do tipo: " + tipo);
    }
}