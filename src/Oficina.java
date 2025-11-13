import java.util.ArrayList;
import java.util.List;

public class Oficina {
    private List<Paquete>oficina;


    public Oficina() {
        oficina = new ArrayList<Paquete>();
        predefinir();
    }

    public void predefinir(){
        Paquete p1 =new Paquete(1,"Quito", 2.25f, "Isaac","enviado");
        Paquete p2 =new Paquete(2,"Cuenca", 4.30f, "Daniela","enviado");
        Paquete p3 =new Paquete(3,"Manta", 1.26f, "Matías","enviado");
        Paquete p4 =new Paquete(4,"Guayaquil", 7.45f, "Alejandro","enviado");
        Paquete p5 =new Paquete(5,"Ibarra", 8.01f, "Mateo","enviado");
        oficina.add(p1);
        oficina.add(p2);
        oficina.add(p3);
        oficina.add(p4);
        oficina.add(p5);
    }

    public void ordenar(){

        Paquete pack;

        for (int i = 0; i < oficina.size()-1; i++) {
            for (int j = 1+1; j < oficina.size(); j++) {
                if(oficina.get(i).getPeso()>oficina.get(j).getPeso()){
                    pack=oficina.get(i);
                    oficina.set(i,oficina.get(j));
                    oficina.set(j,pack);
                }

            }

        }
    }

    public List<Paquete> getOficina() {
        return oficina;
    }
}
