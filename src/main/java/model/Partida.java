package model;

public class Partida {
    private Time timeA;
    private Time timeB;
    private int golsTimeA;
    private int golsTimeB;
    private int cartoesTimeA;
    private int cartoesTimeB;
    private int catoesVermelhosTimeA;
    private int catoesVermelhosTimeB;
    private String arbitro;
    private int escanteiosTimeA;
    private int escanteiosTimeB;

    public String getArbitro() {
        return arbitro;
    }

    public int getCatoesVermelhosTimeA() {
        return catoesVermelhosTimeA;
    }

    public int getCatoesVermelhosTimeB() {
        return catoesVermelhosTimeB;
    }

    public int getCartoesTimeA() {
        return cartoesTimeA;
    }

    public int getCartoesTimeB() {
        return cartoesTimeB;
    }

    public Time getTimeA() {
        return timeA;
    }

    public Time getTimeB() {
        return timeB;
    }

    public int getGolsTimeA() {
        return golsTimeA;
    }

    public int getGolsTimeB() {
        return golsTimeB;
    }

    public int getEscanteiosTimeA() {
        return escanteiosTimeA;
    }

    public int getEscanteiosTimeB() {
        return escanteiosTimeB;
    }

    public Partida(Time timeA, Time timeB, int golsTimeA, int golsTimeB, int cartoesTimeA, int catoesVermelhosTimeA , int catoesVermelhosTimeB, String arbitro, int escanteiosTimeA, int escanteiosTimeB){
        if (golsTimeA < 0 || golsTimeB < 0)
        {
            throw new IllegalArgumentException("Gols não podem ser negativos");
        }
        this.timeA = timeA;
        this.timeB = timeB;
        this.golsTimeA = golsTimeA;
        this.golsTimeB = golsTimeB;
        this.cartoesTimeA = cartoesTimeA;
        this.cartoesTimeB = cartoesTimeB;
        this.catoesVermelhosTimeA = catoesVermelhosTimeA;
        this.catoesVermelhosTimeB = catoesVermelhosTimeB;
        this.arbitro = arbitro;
        this.escanteiosTimeA = escanteiosTimeA;
        this.escanteiosTimeB = escanteiosTimeB;

    }
}
