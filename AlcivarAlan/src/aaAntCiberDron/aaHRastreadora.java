package aaAntCiberDron;

public class aaHRastreadora extends aaHervivoro {

    public aaHRastreadora(String aaNombre) {
        super(aaNombre);
    }

    @Override
    public boolean aaAlimentarse(aaAlimento alimento) {
        // La HRastreadora solo vive si su alimento es "Herbívoro"
        if (alimento.aaGetNombre().equalsIgnoreCase("Herbivoro")) {
            aaEstado = "VIVE";
            return true;
        } else {
            aaEstado = "MUERE";
            return false;
        }
    }

    @Override
    public String toString() {
        return "Hormiga Rastreadora - " + aaNombre + " - Estado: " + aaEstado;
    }
}
