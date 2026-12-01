
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Contenedor implements Elemento {

    private ArrayList<Elemento> elementos;
    private Comparator<Compra> comparador;

    public Contenedor(Comparator<Compra> comparador) {
        this.elementos = new ArrayList<>();
        this.comparador = comparador;
    }

    protected Comparator<Compra> getComparador() {
        return this.comparador;
    }

    public boolean isEntregado() {
        for (Elemento elemento : elementos) {
            if (!elemento.isEntregado()) {
                return false;
            }
        }
        return true;
    }

    public String getCiudadDestino() {
        if (elementos.isEmpty()) {
            return null;
        }

        return elementos.get(0).getCiudadDestino();
    }

    public double getTiempoEstimadoEntrega() {
        double tiempoMaximo = 0;
        if (elementos.isEmpty()) {
            return tiempoMaximo;
        }
        tiempoMaximo = elementos.get(0).getTiempoEstimadoEntrega();
        for (Elemento elemento : elementos) {
            double tiempoElemento = elemento.getTiempoEstimadoEntrega();
            if (tiempoElemento > tiempoMaximo) {
                tiempoMaximo = tiempoElemento;
            }
        }

        return tiempoMaximo;
    }

    public void agregarElemento(Elemento elemento) {
        String ciudadNueva = elemento.getCiudadDestino();

        if (ciudadNueva == null) {
            return;
        }

        String ciudadContenedor = getCiudadDestino();

        // Si el contenedor no tiene ciudad, el primer elemento con ciudad la determina.
        // si la ciudad del contenedor no esta definida se agrega
        // siempre y cuando la ciudad del elemento tampoco sea null
        if (ciudadContenedor == null || ciudadNueva.equals(ciudadContenedor)) {
            elementos.add(elemento);
        }
    }

    public List<Compra> getComprasPendientes() {
        List<Compra> resultado = new ArrayList<>();

        for (Elemento elemento : elementos) {
            resultado.addAll(elemento.getComprasPendientes());
        }

        return resultado;
    }

    public Compra getSiguienteCompra() {
        List<Compra> comprasPendientes = getComprasPendientes();

        if (comprasPendientes.isEmpty()) {
            return null;
        }

        Collections.sort(comprasPendientes, comparador);
        return comprasPendientes.get(0);
    }

    public boolean isEmpty() {
        return elementos.isEmpty();
    }

    protected Contenedor crearCopia() {
        return new Contenedor(this.comparador);
    }

    public Contenedor copiar(Criterio criterio) {

        Contenedor copia = crearCopia();

        for (Elemento elemento : elementos) {

            Elemento copiaElemento = elemento.copiar(criterio);

            if (copiaElemento != null) {
                copia.agregarElemento(copiaElemento);
            }
        }

        if (copia.isEmpty()) {
            return null;
        }

        return copia;
    }
}
