public class Lectura {
    private String codigo;
    private double numValor;

    public Lectura(String codigo, double numValor) {
        this.codigo = codigo;
        this.numValor = numValor;

    }

    public String getCodigo() {
        return codigo;
    }

    public double getNumValor() {
        return numValor;
    }


    @Override
    public String toString() {
        String s;
        if (codigo == null || codigo.isEmpty()) {
            s = "SIN_COD";
        } else {
            s = codigo;
        }
        return s + ": " + numValor;
    }
}
