public class Paquete {
    private int trackId;
    private String ubicacion;
    private float peso;
    private String receptor;
    private String estado;

    public Paquete(int trackId, String ubicacion, float peso, String receptor, String estado) {
        this.trackId = trackId;
        this.ubicacion = ubicacion;
        this.peso = peso;
        this.receptor = receptor;
        this.estado = estado;
    }

    public int getTrackId() {
        return trackId;
    }

    public void setTrackId(int trackId) {
        this.trackId = trackId;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public float getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    public String getReceptor() {
        return receptor;
    }

    public void setReceptor(String receptor) {
        this.receptor = receptor;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Paquete" + "\n"+
                "trackId:" + trackId + "\n"+
                "ubicacion:" + ubicacion + '\n' +
                "peso:" + peso + "\n"+
                "receptor:" + receptor + '\n' +
                "estado:" + estado ;
    }
}
