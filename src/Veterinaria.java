public class Veterinaria {
    private Consultorio consultorio;

    public Veterinaria() {
        this.consultorio = new Consultorio("101", "Planta Baja");
    }

    public void atender(Animal a) {
        System.out.println("Atendiendo en " + consultorio + ":");
        a.sonido();
    }

    public Consultorio getConsultorio() {
        return consultorio;
    }

    public void setConsultorio(Consultorio consultorio) {
        this.consultorio = consultorio;
    }
}