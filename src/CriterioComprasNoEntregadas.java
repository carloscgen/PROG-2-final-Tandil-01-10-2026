
public class CriterioComprasNoEntregadas extends Criterio {

    @Override
    public boolean cumple(Compra compra) {
        return !compra.isEntregado();
    }
}
