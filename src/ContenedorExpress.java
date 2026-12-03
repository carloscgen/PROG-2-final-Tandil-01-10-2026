public class ContenedorExpress extends Contenedor {

    public ContenedorExpress() {
        super();
    }

    protected ContenedorExpress crearCopia() {
        return new ContenedorExpress();
    }

    public double getTiempoEstimadoEntrega() {
        double tiempoNormal = super.getTiempoEstimadoEntrega();
        double tiempoExpress = tiempoNormal - 5;

        if (tiempoExpress < 1) {
            return 1;
        }

        return tiempoExpress;
    }
}
