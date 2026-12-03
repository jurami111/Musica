package com.powerband.network;

import com.powerband.bridge.abstraction.Instrument;
import com.powerband.common.constants.ConstantesInstrumentos;
import java.io.IOException;

final class GestorGestos implements AutoCloseable {
    private final Instrument instrumento;
    private int nota = ConstantesInstrumentos.NOTA_MOVIL_INICIAL;
    private boolean giroArmado = true;
    private boolean movimientoArmado = true;
    private Integer notaActiva;

    GestorGestos(Instrument instrumento) {
        this.instrumento = instrumento;
    }

    void procesar(MuestraSensores muestra) throws IOException {
        int notaAnterior = nota;
        double giro = muestra.gz();
        if (Math.abs(giro) < ConstantesInstrumentos.UMBRAL_GIRO_REARME) {
            giroArmado = true;
        } else if (giroArmado && giro >= ConstantesInstrumentos.UMBRAL_GIRO) {
            nota = Math.min(ConstantesInstrumentos.NOTA_MOVIL_MAXIMA, nota + 1);
            giroArmado = false;
        } else if (giroArmado && giro <= -ConstantesInstrumentos.UMBRAL_GIRO) {
            nota = Math.max(ConstantesInstrumentos.NOTA_MOVIL_MINIMA, nota - 1);
            giroArmado = false;
        }

        if (notaActiva != null && nota != notaAnterior) {
            instrumento.terminarNota(notaActiva);
            notaActiva = null;
            instrumento.iniciarNota(nota, ConstantesInstrumentos.DURACION_NOTA_MS);
            notaActiva = nota;
        }

        double magnitud = Math.hypot(Math.hypot(muestra.ax(), muestra.ay()), muestra.az());
        double movimiento = Math.abs(magnitud - ConstantesInstrumentos.GRAVEDAD);
        if (movimiento < ConstantesInstrumentos.UMBRAL_MOVIMIENTO_REARME) {
            movimientoArmado = true;
        } else if (movimiento >= ConstantesInstrumentos.UMBRAL_MOVIMIENTO
                && movimientoArmado && notaActiva == null) {
            instrumento.iniciarNota(nota, ConstantesInstrumentos.DURACION_NOTA_MS);
            notaActiva = nota;
            movimientoArmado = false;
        }
    }

    @Override
    public void close() throws IOException {
        if (notaActiva != null) {
            instrumento.terminarNota(notaActiva);
            notaActiva = null;
        }
    }
}
