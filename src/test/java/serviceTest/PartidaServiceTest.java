package serviceTest;

import model.Partida;
import model.Time;
import org.junit.Test;
import service.PartidaService;

import static org.junit.Assert.assertEquals;

public class PartidaServiceTest {

    @Test
    public void deveRetornarEmpate() {
        Time brasil = new Time("Brasil");
        Time portugal = new Time("Portugal");

        Partida partida = new Partida(brasil, portugal, 1, 1, 0, 0 , 0, "Kevin",7, 9);
        PartidaService service = new PartidaService();

        String resultado = service.definirResultado(partida);
        assertEquals("EMPATE", resultado);
    }

    @Test
    public void deveRetornarQuemGanhaEmCartoes() {
        Time croacia = new Time("Croacia");
        Time dinamarca = new Time("Dinamarca");

        Partida partida = new Partida(croacia, dinamarca, 1, 1, 4, 6, 4, "Luiz", 7, 9);
        PartidaService service = new PartidaService();

        String resultado = service.ganharBaseCartoes(partida);
        assertEquals("Time B vence", resultado);
    }

    @Test
    public void deveRetornarQuemPerdeuEmCartoes() {
        Time corintia = new Time("corintia");
        Time paulista = new Time("paulista");

        Partida partida = new Partida(corintia, paulista, 1, 1, 2, 2,4, "daron", 7, 9);
        PartidaService service = new PartidaService();

        String resultado = service.perderBaseCartoes(partida);
        assertEquals("Time A perdeu", resultado);
    }
    @Test
    public void partidaJustaOuInjusta() throws IllegalAccessException {
        Time brasil = new Time("Brasil");
        Time argentina = new Time("Argentina");

        Partida partida = new Partida(brasil, argentina, 3, 1, 3, 8, 4,"Klaus", 7, 9);
        PartidaService service = new PartidaService();

        String resultado = service.partidaJusta(partida);

        assertEquals("A partida foi bem arbitrada", resultado);
    }

    @Test
    public void deveRetornarQuemFezMaisEscanteios(){
        Time brasil = new Time("Brasil");
        Time argentina = new Time("Argentina");

        Partida partida = new Partida(brasil, argentina, 3, 1, 3, 8, 4,"Klaus", 7, 9);
        PartidaService service = new PartidaService();

        String resultado = service.quemFezMaisEscanteios(partida);

        assertEquals("Argentina", resultado);

    }

}