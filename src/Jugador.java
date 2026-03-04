import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javax.swing.JPanel;

public class Jugador {
    private final int TOTAL_CARTAS = 10;
    private final int MARGEN_IZQUIERDA = 10;
    private final int MARGEN_SUPERIOR = 10;
    private final int DISTANCIA = 40;

    private Random r = new Random();
    private Carta[] cartas = new Carta[TOTAL_CARTAS];

    public void repartir() {
        for (int i = 0; i < TOTAL_CARTAS; i++) {
            cartas[i] = new Carta(r);
        }
    }

    public void mostrar(JPanel pnl) {
        pnl.setLayout(null);
        pnl.removeAll();
        int xCarta = MARGEN_IZQUIERDA + TOTAL_CARTAS * DISTANCIA;
        for (Carta carta : cartas) {
            carta.mostrar(xCarta, MARGEN_SUPERIOR, pnl);
            xCarta -= DISTANCIA;
        }
        pnl.repaint();
    }

    public String getGrupos() {
        String resultado = "No se encontraron grupos";
        int[] contadores = new int[NombreCarta.values().length];
        for (Carta carta : cartas) {
            contadores[carta.getNombre().ordinal()]++;
        }

        boolean hayGrupos = false;
        for (int contador : contadores) {
            if (contador >= 2) {
                hayGrupos = true;
                break;
            }
        }
        if (hayGrupos) {
            resultado = "Se encontraron los siguientes grupos:\n";
            int indice = 0;
            for (int contador : contadores) {
                if (contador >= 2) {
                    resultado+= Grupo.values()[contador].toString()+ " de " +NombreCarta.values()[indice].toString()+"\n";
                }
                indice++;
            }
        }
        return resultado;
    }
    
    
    public String getEscaleras() {
        boolean[] enEscalera = new boolean[TOTAL_CARTAS];
        StringBuilder sb = new StringBuilder();
        boolean hayEscaleras = false;

        for (Pinta pinta : Pinta.values()) {
            List<int[]> cartasPinta = new ArrayList<>(); 
            for (int j = 0; j < TOTAL_CARTAS; j++) {
                if (cartas[j] != null && cartas[j].getPinta() == pinta) {
                    cartasPinta.add(new int[]{cartas[j].getOrdenEnPinta(), j});
                }
            }
            if (cartasPinta.size() < 3) continue;

            cartasPinta.sort((a, b) -> a[0] - b[0]);

            int inicio = 0;
            while (inicio < cartasPinta.size()) {
                int fin = inicio;
                while (fin + 1 < cartasPinta.size() &&
                        cartasPinta.get(fin + 1)[0] == cartasPinta.get(fin)[0] + 1) {
                    fin++;
                }
                int longitud = fin - inicio + 1;
                if (longitud >= 3) {
                    hayEscaleras = true;
                    sb.append("Escalera de ")
                            .append(NombreCarta.values()[cartasPinta.get(inicio)[0] - 1])
                            .append(" a ")
                            .append(NombreCarta.values()[cartasPinta.get(fin)[0] - 1])
                            .append(" de ").append(pinta).append("\n");
                    for (int k = inicio; k <= fin; k++) {
                        enEscalera[cartasPinta.get(k)[1]] = true;
                    }
                }
                inicio = fin + 1;
            }
        }

        if (!hayEscaleras) {
            return "No se encontraron escaleras";
        }
        return sb.toString();
    }

  
    public boolean[] getIndicesEnEscalera() {
        boolean[] enEscalera = new boolean[TOTAL_CARTAS];

        for (Pinta pinta : Pinta.values()) {
            List<int[]> cartasPinta = new ArrayList<>();
            for (int j = 0; j < TOTAL_CARTAS; j++) {
                if (cartas[j] != null && cartas[j].getPinta() == pinta) {
                    cartasPinta.add(new int[]{cartas[j].getOrdenEnPinta(), j});
                }
            }
            if (cartasPinta.size() < 3) continue;
            cartasPinta.sort((a, b) -> a[0] - b[0]);

            int inicio = 0;
            while (inicio < cartasPinta.size()) {
                int fin = inicio;
                while (fin + 1 < cartasPinta.size() &&
                        cartasPinta.get(fin + 1)[0] == cartasPinta.get(fin)[0] + 1) {
                    fin++;
                }
                int longitud = fin - inicio + 1;
                if (longitud >= 3) {
                    for (int k = inicio; k <= fin; k++) {
                        enEscalera[cartasPinta.get(k)[1]] = true;
                    }
                }
                inicio = fin + 1;
            }
        }

        return enEscalera;
    }
}