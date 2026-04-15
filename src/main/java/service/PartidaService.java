package service;

import model.Partida;

public class PartidaService {

    public String definirResultado(Partida partida) {
        if (partida.getGolsTimeA() > partida.getGolsTimeB()) {
            return partida.getTimeA().getNome();
        } else if (partida.getGolsTimeB() > partida.getGolsTimeA()) {
            return partida.getTimeB().getNome();
        } else {
            return "EMPATE";
        }
    }

    public String ganharBaseCartoes(Partida partida) {
        if (partida.getCartoesTimeA() < partida.getCartoesTimeB()) {
            return "Time A vence";
        } else if (partida.getCartoesTimeB() < partida.getCartoesTimeA()) {
            return "Time B vence";
        } else {
            return "Empate em cartões";
        }
    }

    public String perderBaseCartoes(Partida partida) {
        if (partida.getCartoesTimeA() > partida.getCartoesTimeB()) {
            return "Time A perdeu";
        } else if (partida.getCartoesTimeB() > partida.getCartoesTimeA()) {
            return "Time B perdeu";
        } else {
            return "Empate em cartões";
        }
    }
    public String partidaJusta(Partida partida){
        if (partida.getArbitro() == "Klaus"){
            return "A partida foi bem arbitrada";
        } else {
            return "A partida pode ter sido injusta";
        }
    }

    public String quemFezMaisEscanteios(Partida partida) {
        if (partida.getEscanteiosTimeA() > partida.getEscanteiosTimeB()) {
            return partida.getTimeA().getNome();
        } else if (partida.getEscanteiosTimeB() > partida.getEscanteiosTimeA()) {
            return partida.getTimeB().getNome();
        } else {
            return "EMPATE";
        }
    }
}