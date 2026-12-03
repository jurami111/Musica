package com.powerband.bridge.implementor;

import com.powerband.common.constants.SynthConstants;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class LeadSynthCommand implements SynthImplementor {
    private final EmisorOsc emisor;
    private final Map<Integer, Integer> nodosSostenidos = new HashMap<>();

    public LeadSynthCommand(EmisorOsc emisor) {
        this.emisor = Objects.requireNonNull(emisor, "emisor");
    }

    public SynthImplementor sintetizadorSostenido() {
        return new SynthImplementor() {
            @Override
            public void iniciarNota(int nota, int duracionMs) throws IOException {
                ValidadorNotas.validarDuracion(duracionMs);
                iniciarNotaSostenida(nota, SynthConstants.TERCERA_MAYOR);
            }

            @Override
            public void terminarNota(int nota) throws IOException {
                terminarNotaSostenida(nota);
            }
        };
    }

    @Override
    public void iniciarNota(int nota, int duracionMs) throws IOException {
        iniciarNota(nota, duracionMs, SynthConstants.TERCERA_MAYOR);
    }

    public void iniciarNota(int nota, int duracionMs, int tercera) throws IOException {
        ValidadorNotas.validarNota(nota);
        ValidadorNotas.validarDuracion(duracionMs);
        validarTercera(tercera);
        emisor.crearSintetizador(SynthConstants.NOMBRE_PIANO,
                "note", nota, "durMs", duracionMs, "third", tercera);
    }

    public synchronized void iniciarNotaSostenida(int nota, int tercera) throws IOException {
        ValidadorNotas.validarNota(nota);
        validarTercera(tercera);
        if (!nodosSostenidos.containsKey(nota)) {
            int nodo = emisor.crearSintetizador(SynthConstants.NOMBRE_PIANO_SOSTENIDO,
                    "note", nota, "third", tercera, "gate", 1);
            nodosSostenidos.put(nota, nodo);
        }
    }

    public synchronized void terminarNotaSostenida(int nota) throws IOException {
        ValidadorNotas.validarNota(nota);
        Integer nodo = nodosSostenidos.get(nota);
        if (nodo != null) {
            emisor.cambiarParametros(nodo, "gate", 0);
            nodosSostenidos.remove(nota);
        }
    }

    public synchronized void terminarTodasSostenidas() throws IOException {
        IOException fallo = null;
        for (Map.Entry<Integer, Integer> nota : Map.copyOf(nodosSostenidos).entrySet()) {
            try {
                emisor.cambiarParametros(nota.getValue(), "gate", 0);
                nodosSostenidos.remove(nota.getKey());
            } catch (IOException error) {
                if (fallo == null) {
                    fallo = error;
                } else {
                    fallo.addSuppressed(error);
                }
            }
        }
        if (fallo != null) {
            throw fallo;
        }
    }

    private static void validarTercera(int tercera) {
        if (tercera != SynthConstants.TERCERA_MAYOR && tercera != SynthConstants.TERCERA_MENOR) {
            throw new IllegalArgumentException("La tercera del piano debe ser 3 o 4");
        }
    }

    @Override
    public void terminarNota(int nota) {
        ValidadorNotas.validarNota(nota);
    }
}
