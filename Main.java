public class Main {
    public static void main(String[] args) {

        // COMPOSIÇÃO
        System.out.println("COMPOSIÇÃO");
        Carro carro = new Carro("V8");
        carro.mostraCarro();

        // AGREGAÇÃO
        System.out.println("\nAGREGAÇÃO");
        Professor prof = new Professor("Douglas");
        Escola escola = new Escola("Escola Sesc", prof);
        escola.mostraEscola();

        // DEPENDÊNCIA
        System.out.println("\nDEPENDÊNCIA");
        Cliente cliente = new Cliente("Nathaly");
        Servico servico = new Servico();
        cliente.contrataServico(servico);
    }
}