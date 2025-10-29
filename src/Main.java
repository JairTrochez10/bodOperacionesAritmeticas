import Clases.Operaciones;
public class Main {
    public static void main(String[] args) {

        Operaciones op = new Operaciones();

        op.suma(10, 5);
        op.resta(20, 7);
        op.multiplicacion(6, 4);
        op.division(20f, 4f);
        op.potencia(2, 5);
    }
}