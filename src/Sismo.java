import java.util.ArrayList;

public class Sismo {
    private String region;
    private String epicentro;
    private float magnitud;
    private ArrayList<Sismo> sismos;

    public Sismo(String region, String epicentro, float magnitud) {
        this.region = region;
        this.epicentro = epicentro;
        this.magnitud = magnitud;
        sismos = new ArrayList<>();
    }

    public void addSismo(Sismo s){
        sismos.add(s);
    }

    @Override
    public String toString(){
        return region + " " + epicentro + " " + magnitud;
    }

    public void listSismos(){
        for (Sismo s : sismos){
            System.out.println(s.toString());
        }
    }
}
