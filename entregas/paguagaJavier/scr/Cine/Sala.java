package entregas.paguagaJavier.scr.Cine;

public class Sala {
    
    private int numero;
    private int capacidad;

    public Sala(int numero, int capacidad) {
        this.numero = numero;
        this.capacidad = capacidad;
    }

    public Sala() {
    }

    public Sala(Sala sala) {
        this.numero = sala.numero;
        this.capacidad = sala.capacidad;
    }

    public Sala clone() {
        return new Sala(this);
    }

    public int Id() { return numero; }
    public int Capacidad() { return capacidad; }
}

