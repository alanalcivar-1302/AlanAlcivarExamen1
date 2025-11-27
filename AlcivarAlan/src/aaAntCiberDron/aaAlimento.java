package aaAntCiberDron;

public abstract class aaAlimento {
    protected String aaTipo; // ejemplo: "Herbivoro", "Carnivoro", "Omnivoro"
    protected String aaNombre; // nombre descriptivo opcional

    public aaAlimento(String aaTipo, String aaNombre) {
        this.aaTipo = aaTipo;
        this.aaNombre = aaNombre;
    }

    public String aaGetTipo() {
        return aaTipo;
    }

    public String aaGetNombre() {
        return aaNombre;
    }

    @Override
    public String toString() {
        return aaNombre + " (" + aaTipo + ")";
    }
}


