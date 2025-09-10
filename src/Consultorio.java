public class Consultorio {
    private String numero;
    private String ubicacion;

    public Consultorio(String numero, String ubicacion) {
        this.numero = numero;
        this.ubicacion = ubicacion;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    @Override
    public String toString() {
        return "Consultorio " + numero + " - " + ubicacion;
    }
}
