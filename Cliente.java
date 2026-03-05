public class Cliente {
    private String nome;

    public Cliente(String nome) {
        this.nome = nome;
    }

    public void contrataServico(Servico servico) {
        System.out.println("Cliente " + nome + " contrato de serviço");
        servico.executarServico();
    }
}