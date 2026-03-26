import java.util.ArrayList;
import java.util.Scanner;

public class Torneo {

    public ArrayList<Equipo> equipos = new ArrayList<>();

    public String ubicacion;
    private String deporte;

    public enum Deporte {
        Voleibol,
        Ajedrez,
        Padel,
        Baloncesto;
    }

    public Torneo(String ubi, ArrayList<Equipo> equipos, String deporte) {
        setEquipos(equipos);
        setUbicacion(ubi);
        setDeporte(deporte);
    }

    public void crearTorneo() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el deporte del torneo: ");
        setDeporte(Deporte.valueOf(sc.nextLine()));
        System.out.println("Ingrese el ubicacion del torneo: ");
        setUbicacion(sc.nextLine());
        System.out.println("Ingrese el número de equipos participantes: ");
        int numParticipantes = sc.nextInt();
        if  (numParticipantes % 2 != 0) {
            System.out.println("El número de equipos debe ser par");
        } else  {
            setEquipos(new ArrayList<>());
        }

        new Torneo(ubicacion, equipos, deporte);

    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public void setEquipos(ArrayList<Equipo> equipos) {
        this.equipos = equipos;
    }

    public void setDeporte(Deporte deportes, String dep) {
        for  (Deporte deporte : Deporte.values()) {
            if (dep.equals(deportes.ordinal())) {} // no va
        }
        this.deporte = dep;
    }
}
