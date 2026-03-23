package controller;

import model.Camisa;

public class JogoController {

    public static String jogar(Camisa j, Camisa m) {

        int pj = 0, pm = 0;

        if (j.partidas > m.partidas) pj++; else pm++;
        if (j.vitorias > m.vitorias) pj++; else pm++;
        if (j.derrotas < m.derrotas) pj++; else pm++;
        if (j.golsPro > m.golsPro) pj++; else pm++;
        if (j.golsContra < m.golsContra) pj++; else pm++;

        return (pj > pm) ? "Você venceu!" : "Você perdeu!";
    }
}