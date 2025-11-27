package aaAntCiberDron;

public abstract class aaHervivoro implements IaaHormiga {

    protected String aaNombre;
    protected String aaEstado; // "VIVE" o "MUERE"

    public aaHervivoro(String aaNombre) {
        this.aaNombre = aaNombre;
        this.aaEstado = "VIVE";
    }

    @Override
    public abstract boolean aaAlimentarse(aaAlimento alimento);

    public String aaGetEstado() {
        return aaEstado;
    }
}

