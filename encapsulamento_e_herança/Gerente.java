package encapsulamento_e_herança;

public class Gerente extends Funcionario {

    private final double bonus = 1000.0;

    public double calcularSalarioFinal() {
        return getSalario() + bonus;
    }
}