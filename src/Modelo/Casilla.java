package Modelo;

public class Casilla {
    private boolean mina;
    private boolean descubierta;
    private boolean bandera;
    private int minasAdyacentes;

    public Casilla() {
        this.mina = false;
        this.descubierta = false;
        this.bandera = false;
        this.minasAdyacentes = 0;
    }

    public boolean tieneMina() {
        return mina;
    }

    public void ponerMina() {
        this.mina = true;
    }

    public boolean estaDescubierta() {
        return descubierta;
    }

    public void descubrir() {
        this.descubierta = true;
    }

    public boolean tieneBandera() {
        return bandera;
    }

    public void alternarBandera() {
        if (!descubierta) {
            this.bandera = !bandera;
        }
    }

    public int getMinasAdyacentes() {
        return minasAdyacentes;
    }

    public void setMinasAdyacentes(int cantidad) {
        this.minasAdyacentes = cantidad;
    }
}
