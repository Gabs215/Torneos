import java.util.ArrayList;
import java.util.Scanner;

public class Equipo {

    private int participantes = 0;
    private int listaEquipos = 1;
    private String nombreEquipo;
    private int participaciones = 0;
    private int victorias = 0;
    private int derrotas = 0;
    private float kda;
    ArrayList<Equipo> equipos = new ArrayList<>();


    public Equipo(int participantes){
        this.nombreEquipo = "Equipo " + listaEquipos;
        this.participantes = participantes;
        listaEquipos++;
    }

    public void crearEquipo(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el numero de miembros: ");
        participantes = sc.nextInt();
        Equipo equipo = new Equipo(participantes);
        equipos.add(equipo);
    }

    public void mostrarEquipo(Equipo e){

        e.kda = (float) e.victorias /e.derrotas;
        System.out.println(e.nombreEquipo + "\n"
                + "------------------"
                + "Miembros: " + e.participantes + "\n"
                + "Candidad de torneos participados: " + e.participaciones
                + "Victorias: " + e.victorias + "\n"
                + "Derrotas: " + e.derrotas + "\n"
                + "Porcentaje de vistoria: " + e.kda + "\n"
                + "------------------");
    }

    public int jugarEquipo(Equipo e){
        return (int) (Math.random() * 100);
    }
}
