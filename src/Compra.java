
import java.util.ArrayList;
import java.util.List;

public class Compra implements Elemento {

    private List<String> identificadoresProductos;
    private Destinatario destinatario;
    private boolean entregado = false;
    private double tiempoEstimadoEntrega;
    private double distancia;

    public Compra(Destinatario destinatario, double distancia, List<String> identificadoresProductos,
            double tiempoEstimadoEntrega) {
        this.destinatario = destinatario.copiar();
        this.distancia = distancia;
        this.identificadoresProductos = new ArrayList<>(identificadoresProductos);
        this.tiempoEstimadoEntrega = tiempoEstimadoEntrega;
    }

    public List<String> getIdentificadores() {
        return new ArrayList<>(this.identificadoresProductos);
    }

    public void marcarEntregado() {
        this.entregado = true;
    }

    public boolean isEntregado() {
        return entregado;
    }

    public double getTiempoEstimadoEntrega() {
        return tiempoEstimadoEntrega;
    }

    public Destinatario getDestinatario() {
        return destinatario.copiar();
    }

    public String getCiudadDestino() {
        return destinatario.getCiudad();
    }

    public int cantidadProductos() {
        return identificadoresProductos.size();
    }

    public double getDistancia() {
        return distancia;
    }

    public Compra copiar(Criterio criterio) {
        if (!criterio.cumple(this)) {
            return null;
        }

        Compra copia = new Compra(
                getDestinatario(),
                distancia,
                getIdentificadores(),
                tiempoEstimadoEntrega);

        copia.entregado = isEntregado();

        return copia;
    }

    public ArrayList<Compra> getComprasPendientes() {
        ArrayList<Compra> resultado = new ArrayList<>();

        if (!isEntregado()) {
            resultado.add(this);
        }

        return resultado;
    }
}
